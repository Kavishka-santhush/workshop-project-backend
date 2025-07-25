package com.omis.workshopManagementSystemOUSL.service.job.impl;

import com.omis.workshopManagementSystemOUSL.mapper.JobMapper;
import com.omis.workshopManagementSystemOUSL.models.item.Item;
import com.omis.workshopManagementSystemOUSL.models.job.Job;
import com.omis.workshopManagementSystemOUSL.models.job.JobStatus;
import com.omis.workshopManagementSystemOUSL.models.status.EStatus;
import com.omis.workshopManagementSystemOUSL.models.status.Status;
import com.omis.workshopManagementSystemOUSL.models.user.User;
import com.omis.workshopManagementSystemOUSL.payload.request.job_creation_request.JobCreationDTO;
import com.omis.workshopManagementSystemOUSL.payload.request.CommentDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.item.ItemSpareShortDetailsDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.job_responce.FullJobDetailsDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.job_responce.JobResponseDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.job_responce.JobResponseShortDTO;
import com.omis.workshopManagementSystemOUSL.repository.item.ItemRepository;
import com.omis.workshopManagementSystemOUSL.repository.job.JobRepository;
import com.omis.workshopManagementSystemOUSL.repository.job.JobStatusRepository;
import com.omis.workshopManagementSystemOUSL.repository.status.StatusRepo;
import com.omis.workshopManagementSystemOUSL.repository.user.UserRepository;
import com.omis.workshopManagementSystemOUSL.security.services.UserDetailsImpl;
import com.omis.workshopManagementSystemOUSL.service.job.JobService;
import com.omis.workshopManagementSystemOUSL.service.job.impl.JobStatusService;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Slf4j
@Service
@Transactional
public class JobServiceImple implements JobService {

    @Autowired
    JobRepository jobRepository;

    @Autowired
    JobStatusRepository jobStatusRepository;

    @Autowired
    UserRepository userRepository;

    @Autowired
    private JobStatusService jobStatusService;

    private final JobMapper jobMapper;

    @Autowired
    private StatusRepo statusRepo;

    @Autowired
    private ItemRepository itemRepository;

    public JobServiceImple(JobMapper jobMapper) {
        this.jobMapper = jobMapper;
    }

    @Override
    public Status changeJobStatusByJobRefNo(Long jobId, int statusId) {
        try {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();

            Job job = jobRepository.findById(jobId)
                    .orElseThrow(() -> new RuntimeException("Job not found."));
            Status status = statusRepo.findById(statusId)
                    .orElseThrow(() -> new RuntimeException("Status not found."));

            EStatus currentStatus = job.getCurrentStatus().getStatus();

            if (EStatus.acknowledged.equals(status.getStatus())) {
                Long rowCount = jobRepository.countAllJobs();
                job.setJobNo(rowCount);
            }

            if (currentStatus == EStatus.acknowledged) {
                if (Objects.equals(status.getStatus().toString(), "pending") || Objects.equals(status.getStatus().toString(), "approved")) {
                    throw new RuntimeException("can't change job status");
                }
                if (Objects.equals(status.getStatus().toString(), "acknowledged")) {
                    throw new RuntimeException("You have already acknowledged the job");
                }
            }

            job.setCurrentStatus(status);
            jobRepository.save(job);

            // Record status change as a comment
            CommentDTO commentDTO = new CommentDTO();
            commentDTO.setJobId(jobId);
            commentDTO.setComment("Status changed to " + status.getStatus().name());
            commentDTO.setCreatedBy(userDetails.getId()); // current user ID
            jobStatusService.addComment(commentDTO);

            return status;
        } catch (Exception e) {
            throw new RuntimeException("Failed to change job status: " + e.getMessage(), e);
        }
    }

    @Override
    public List<Job> getAllJobs() {
        return jobRepository.findAll();
    }

    @Override
    public JobResponseDTO createJob(JobCreationDTO jobCreationDTO) {

        try {
            var Job = jobMapper.toJob(jobCreationDTO);

            //update the item status to false
            // true: item is working
            // false : item is not working

            //get item id from serial no

            Item item = itemRepository.findBySerialNo(jobCreationDTO.getItemSerialNo()).orElseThrow(()
                    -> new RuntimeException("Item not found.!"));
            item.setStatus(false);
            //save to db
            itemRepository.save(item);

            Job job = jobRepository.save(Job);

            //update job StatusService table whenever new job is created
            //NOTE: for newly created job : current StatusService is Pending

            JobStatus jobStatus = new JobStatus();
            jobStatus.setStatus("Pending");
            jobStatus.setCreatedPerson(job.getCreatedPerson());
            jobStatus.setJobId(job);


            jobStatusRepository.save(jobStatus);


            return jobMapper.toJobResponseDTO(job);
        } catch (Exception e) {
            throw new RuntimeException("Error occurred while creating job and job StatusService", e);
        }

    }

    @Override
    public Job createJobTest(JobCreationDTO jobCreationDTO) {
        var Job = jobMapper.toJob(jobCreationDTO);
        Job job = jobRepository.save(Job);


        return jobRepository.save(job);
    }

    @Override
    public List<JobResponseShortDTO> getAllJobsByCreatedPerson() {

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();

        return jobRepository.findByCreatedPersonUserId(userDetails.getId())
                .stream()
                .map(jobMapper::jobResponseShortDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<JobResponseShortDTO> getAllJobsByDepartmentId() {

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();

        //get department id of the dept-head
        int departmentId = userRepository.findDepartmentIdByUserId(userDetails.getId());

        return jobRepository.findJobsByDepartmentId(departmentId)
                .stream()
                .map(jobMapper::jobResponseShortDTO)
                .collect(Collectors.toList());

    }

//    @Override
//    public Status changeJobStatusByJobRefNo(Long jobId, int statusId) {
//        try {
//
//            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
//            UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();
//
//
//            // Fetch the relevant job object from the database
//            Job job = jobRepository.findById(jobId)
//                    .orElseThrow(() -> new RuntimeException("Job not found."));
//
//                if (Objects.equals(status.getStatus().toString(), "acknowledged")) {
//                    throw new RuntimeException("You have already acknowledged the job");
//                }
//            }

//        }
//    }

//    @Override
//    public List<JobResponseShortDTO> getAllJobsByCurrentStatus(String status) {
//        return jobRepository.findJobByCurrentStatus(status)
//                .stream()
//                .map(jobMapper::jobResponseShortDTO)
//                .collect(Collectors.toList());
//    }

    @Override
    public String assignTechnicianToJob(Long jobRefNo, Long technicianId) {
        // get the relevant job
        Job job = jobRepository.findById(jobRefNo).orElseThrow(() -> new RuntimeException("Job not found."));

        //get the relevant technician
        User technician = userRepository.findById(technicianId).orElseThrow(() -> new RuntimeException("User not found."));

        //set technician to the job object
        job.setTechnician(technician);

        //condition: change the job StatusService as "Todo" after technician was assigned to job
        // status Id for to do is 4
        changeJobStatusByJobRefNo(jobRefNo, 4);

        jobRepository.save(job);
        return technician.getUserName();
    }

    @Override
    public void updateDueDate(Long jobId, String newDueDate) throws Exception {
        Job job = jobRepository.findById(jobId)
                .orElseThrow(() -> new Exception("Job not found with ID: " + jobId));

        // Parse the date string
        if (newDueDate != null) {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSS");
            LocalDateTime parsedDate = LocalDateTime.parse(newDueDate, formatter);
            job.setJobDueDate(parsedDate);
        } else {
            job.setJobDueDate(null);
        }


        jobRepository.save(job);
    }


    @Override
    public String unassignTechnicianFromJob(Long jobRefNo) {
        // get the relevant job
        Job job = jobRepository.findById(jobRefNo).orElseThrow(() -> new RuntimeException("Job not found."));

        //remove technician from the job
        job.setTechnician(null);

        //condition: change the job StatusService as "Acknowledged" after technician was unassigned to job
        // status id for acknowledged is
        changeJobStatusByJobRefNo(jobRefNo, 3);

        jobRepository.save(job);
        return "technician unassigned successfully";
    }


    @Override
    public List<JobResponseShortDTO> getAllJobsByCurrentStatusesAndDepartmentId(String status) {

        //get logged user's department id
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();

        //get department id of the dept-head
        int departmentId = userRepository.findDepartmentIdByUserId(userDetails.getId());


        return jobRepository.findJobsByDepartmentIdAndCurrentStatus(departmentId, status)
                .stream()
                .map(jobMapper::jobResponseShortDTO)
                .collect(Collectors.toList());
    }

    //get all jobs with filters
    @Override
    public Page<JobResponseShortDTO> findByFilters(List<Integer> status, Integer departmentId, String
            sortDirection, Pageable pageable, LocalDateTime startDate, LocalDateTime endDate, Long jobNo) {
        // Fetch jobs with pagination from the repository
        Page<Job> jobsPage = jobRepository.getAllJobsbyFilters(status, departmentId, sortDirection, pageable, startDate, endDate, jobNo);

        // Map the Job entities to JobResponseShortDTO
        List<JobResponseShortDTO> jobResponseShortDTOs = jobsPage.stream()
                .map(jobMapper::jobResponseShortDTO)  // Assuming jobMapper is used to convert Job to JobResponseShortDTO
                .collect(Collectors.toList());

        // Return a Page of JobResponseShortDTO
        return new PageImpl<>(jobResponseShortDTOs, pageable, jobsPage.getTotalElements());
    }


    @Override
    public FullJobDetailsDTO getFullJobDetails(Long jobRefNo) {
        Job job = jobRepository.findById(jobRefNo).orElseThrow(() -> new RuntimeException("Job not found."));
        return jobMapper.toFullJobDetailsDTO(job);
    }

    @Override
    public List<ItemSpareShortDetailsDTO> getSparePartsByJobId(Long jobId) {

        List<Object[]> results = jobRepository.findAllSparePartsByJobId(jobId);

        return results.stream()
                .map(record -> new ItemSpareShortDetailsDTO(
                        (Long) record[0],
                        (String) record[1],
                        (String) record[2]
                ))
                .collect(Collectors.toList());
    }

    //get all jobs assigned to a specific technician:
    @Override
    public Page<JobResponseShortDTO> findJobsAssignedToTechnicianWithFilter(
            List<Integer> status, String sortDirection, Pageable pageable,
            LocalDateTime startDate, LocalDateTime endDate, Long jobNo) {

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();

        // Get logged user's ID (technician)
        Long technicianId = userDetails.getId();

        // Fetch paginated jobs assigned to the technician
        Page<Job> jobsPage = jobRepository.getJobsAssignedToTechnicianWithFilter(
                status, technicianId, sortDirection, pageable, startDate, endDate, jobNo);

        // Map the Job entities to JobResponseShortDTO
        List<JobResponseShortDTO> jobResponseShortDTOs = jobsPage.stream()
                .map(jobMapper::jobResponseShortDTO)
                .collect(Collectors.toList());

        // Return a Page of JobResponseShortDTO
        return new PageImpl<>(jobResponseShortDTOs, pageable, jobsPage.getTotalElements());
    }


    @Override
    public Page<JobResponseShortDTO> getAllJobsByDepartmentIdByFilters(List<Integer> status, String
            sortDirection, Pageable pageable, LocalDateTime startDate, LocalDateTime endDate, Long jobNo) {

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();

        // Get the logged-in user's department ID
        Integer departmentId = userRepository.findDepartmentIdByUserId(userDetails.getId());

        // Fetch jobs with pagination from the repository
        Page<Job> jobsPage = jobRepository.getAllJobsbyFilters(status, departmentId, sortDirection, pageable, startDate, endDate, jobNo);

        // Map the Job entities to JobResponseShortDTO
        List<JobResponseShortDTO> jobResponseShortDTOs = jobsPage.stream()
                .map(jobMapper::jobResponseShortDTO)
                .collect(Collectors.toList());

        // Return a Page of JobResponseShortDTO
        return new PageImpl<>(jobResponseShortDTOs, pageable, jobsPage.getTotalElements());
    }

    @Override
    public Page<JobResponseShortDTO> getJobsByItemOwnerId(List<Integer> status, String sortDirection, Pageable pageable, LocalDateTime startDate, LocalDateTime endDate, Long jobNo) {

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();

        // Get logged user's ID (item owner id)
        Long itemOwnerId = userDetails.getId();

        // Fetch paginated jobs assigned to the technician
        Page<Job> jobsPage = jobRepository.getJobsByItemOwner(status, sortDirection, itemOwnerId, pageable, startDate, endDate, jobNo);
        // Map the Job entities to JobResponseShortDTO
        List<JobResponseShortDTO> jobResponseShortDTOs = jobsPage.stream()
                .map(jobMapper::jobResponseShortDTO)
                .collect(Collectors.toList());

        // Return a Page of JobResponseShortDTO
        return new PageImpl<>(jobResponseShortDTOs, pageable, jobsPage.getTotalElements());
    }

    @Override
    public boolean softDeleteJob(Long jobId) {
        return jobRepository.findById(jobId).map(job -> {
            job.setDeleted(true);
            jobRepository.save(job);
            return true;
        }).orElse(false);
    }

    @Override
    public String updateJobRemarks(Long jobId, String remarks) {
        try {
            jobRepository.updateRemarks(jobId, remarks);
            return "success";
        } catch (Exception e) {
            return e.getMessage();
        }

    }

}

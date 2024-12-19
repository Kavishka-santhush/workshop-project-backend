package com.omis.workshopManagementSystemOUSL.service.job.impl;

import com.omis.workshopManagementSystemOUSL.mapper.JobMapper;
import com.omis.workshopManagementSystemOUSL.models.job.Job;
import com.omis.workshopManagementSystemOUSL.models.job.JobStatus;
import com.omis.workshopManagementSystemOUSL.models.user.User;
import com.omis.workshopManagementSystemOUSL.payload.request.job_creation_request.JobCreationDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.item.ItemSpareShortDetailsDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.job_responce.FullJobDetailsDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.job_responce.JobResponseDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.job_responce.JobResponseShortDTO;
import com.omis.workshopManagementSystemOUSL.repository.job.JobRepository;
import com.omis.workshopManagementSystemOUSL.repository.job.JobStatusRepository;
import com.omis.workshopManagementSystemOUSL.repository.user.UserRepository;
import com.omis.workshopManagementSystemOUSL.security.services.UserDetailsImpl;
import com.omis.workshopManagementSystemOUSL.service.job.JobService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class JobServiceImple implements JobService {

    @Autowired
    JobRepository jobRepository;

    @Autowired
    JobStatusRepository jobStatusRepository;

    @Autowired
    UserRepository userRepository;


    private final JobMapper jobMapper;


    public JobServiceImple(JobMapper jobMapper) {
        this.jobMapper = jobMapper;
    }

    @Override
    public List<Job> getAllJobs() {
        return jobRepository.findAll();
    }

    @Override
    public JobResponseDTO createJob(JobCreationDTO jobCreationDTO) {

        try {
            var Job = jobMapper.toJob(jobCreationDTO);


            Job job = jobRepository.save(Job);

            //update job status table whenever new job is created
            //NOTE: for newly created job : current status is Pending

            JobStatus jobStatus = new JobStatus();
            jobStatus.setStatus("Pending");
            jobStatus.setCreatedPerson(job.getCreatedPerson());
            jobStatus.setJobId(job);

            jobStatusRepository.save(jobStatus);


            return jobMapper.toJobResponseDTO(job);
        } catch (Exception e) {
            throw new RuntimeException("Error occurred while creating job and job status", e);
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

    @Override
    public String changeJobStatusByJobRefNo(Long jobId, String status) {

        try {
            //insert status entry for job status table
            JobStatus jobStatus = new JobStatus();

            jobStatus.setStatus(status);

            //fetching created person object from db
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();

            User user = userRepository.findById(userDetails.getId())
                    .orElseThrow(() -> new RuntimeException("User not found!"));

            jobStatus.setCreatedPerson(user);

            //fetching relevant job object from db
            Job job = jobRepository.findById(jobId).orElseThrow(() -> new RuntimeException("Job not found."));

            // update current status of the job entry in job table
            job.setCurrentStatus(status);
            jobRepository.save(job);

            jobStatus.setJobId(job);

            jobStatusRepository.save(jobStatus);

            return "job status changed successfully";
        } catch (Exception e) {
            e.printStackTrace();

        }

        return "job status changed unsuccessful";
    }


    @Override
    public List<JobResponseShortDTO> getAllJobsByCurrentStatus(String status) {
        return jobRepository.findJobByCurrentStatus(status)
                .stream()
                .map(jobMapper::jobResponseShortDTO)
                .collect(Collectors.toList());
    }

    @Override
    public String assignTechnicianToJob(Long jobRefNo, Long technicianId) {
        // get the relevant job
        Job job = jobRepository.findById(jobRefNo).orElseThrow(() -> new RuntimeException("Job not found."));

        //get the relevant technician
        User technician = userRepository.findById(technicianId).orElseThrow(() -> new RuntimeException("User not found."));

        //set technician to the job object
        job.setTechnician(technician);

        //condition: change the job status as "Todo" after technician was assigned to job
        changeJobStatusByJobRefNo(jobRefNo, "Todo");

        jobRepository.save(job);
        return technician.getUserName();
    }
    @Override
    public void updateDueDate(Long jobId, String newDueDate) throws Exception {
        Job job = jobRepository.findById(jobId)
                .orElseThrow(() -> new Exception("Job not found with ID: " + jobId));

        // Parse the date string
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSS");
        LocalDateTime parsedDate = LocalDateTime.parse(newDueDate, formatter);

        job.setJobDueDate(parsedDate);
        jobRepository.save(job);
    }
    @Override
    public String unassignTechnicianFromJob(Long jobRefNo) {
        // get the relevant job
        Job job = jobRepository.findById(jobRefNo).orElseThrow(() -> new RuntimeException("Job not found."));

        //remove technician from the job
        job.setTechnician(null);

        //condition: change the job status as "Acknowledged" after technician was unassigned to job
        changeJobStatusByJobRefNo(jobRefNo, "Acknowledged");

        jobRepository.save(job);
        return "technician unassigned successfully";
    }


    @Override
    public List<JobResponseShortDTO> getAllJobsByCurrentStatuses(List<String> statuses) {
        return jobRepository.findByCurrentStatusIn(statuses)
                .stream()
                .map(jobMapper::jobResponseShortDTO)
                .collect(Collectors.toList());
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
    public List<JobResponseShortDTO> findByFilters(List<String> status, Integer departmentId, String sortDirection) {
        return jobRepository.getAllJobsbyFilters(status, departmentId, sortDirection)
                .stream()
                .map(jobMapper::jobResponseShortDTO)
                .collect(Collectors.toList());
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
                        (Long) record[2],
                        (String) record[1],
                        (String) record[0]
                ))
                .collect(Collectors.toList());
    }

    //get all jobs assigned to a specific technician:
    @Override
    public List<JobResponseShortDTO> findJobsAssignedToTechnicianWithFilter(List<String> status, String sortDirection) {

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();

        //get logged user's id (technician)
        Long technicianId = userDetails.getId();

        return jobRepository.getJobsAssignedToTechnicianWithFilter(status, technicianId, sortDirection)
                .stream()
                .map(jobMapper::jobResponseShortDTO)
                .collect(Collectors.toList());

    }

    @Override
    public List<JobResponseShortDTO> getAllJobsByDepartmentIdByFilters(List<String> status, String sortDirection) {

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();

        //get the logged users dept Id
        Integer departmentId = userRepository.findDepartmentIdByUserId(userDetails.getId());

        return jobRepository.getAllJobsbyFilters(status, departmentId, sortDirection)
                .stream()
                .map(jobMapper::jobResponseShortDTO)
                .collect(Collectors.toList());
    }


}

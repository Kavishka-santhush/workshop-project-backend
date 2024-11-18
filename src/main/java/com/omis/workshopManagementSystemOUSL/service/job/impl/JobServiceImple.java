package com.omis.workshopManagementSystemOUSL.service.job.impl;

import com.omis.workshopManagementSystemOUSL.mapper.JobMapper;
import com.omis.workshopManagementSystemOUSL.models.job.Job;
import com.omis.workshopManagementSystemOUSL.models.job.JobStatus;
import com.omis.workshopManagementSystemOUSL.payload.request.job_creation_request.JobCreationDTO;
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
    public List<JobResponseShortDTO> getAllJobsByDepartmentId( ) {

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
    public String changeJobStatusByJobRefNo(Long jobRefNo, String status) {

    }


}

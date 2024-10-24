package com.omis.workshopManagementSystemOUSL.service.job.impl;

import com.omis.workshopManagementSystemOUSL.mapper.JobMapper;
import com.omis.workshopManagementSystemOUSL.models.job.Job;
import com.omis.workshopManagementSystemOUSL.payload.request.job_creation_request.JobCreationDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.job_responce.JobResponseDTO;
import com.omis.workshopManagementSystemOUSL.repository.job.JobRepository;
import com.omis.workshopManagementSystemOUSL.service.job.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class JobServiceImple implements JobService {

    @Autowired
    JobRepository jobRepository;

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
        var Job = jobMapper.toJob(jobCreationDTO);
        Job job =  jobRepository.save(Job);
        return jobMapper.toJobResponseDTO(job);
    }

    @Override
    public Job createJobTest(JobCreationDTO jobCreationDTO) {
        var Job = jobMapper.toJob(jobCreationDTO);
        Job job =  jobRepository.save(Job);
        return jobRepository.save(job);
    }



}

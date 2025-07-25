package com.omis.workshopManagementSystemOUSL.service.job.impl;

import com.omis.workshopManagementSystemOUSL.models.job.Job;
import com.omis.workshopManagementSystemOUSL.models.job.JobStatus;
import com.omis.workshopManagementSystemOUSL.payload.request.CommentDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.job_responce.JobStatusDTO;
import com.omis.workshopManagementSystemOUSL.repository.job.JobRepository;
import com.omis.workshopManagementSystemOUSL.repository.job.JobStatusRepository;
import com.omis.workshopManagementSystemOUSL.repository.user.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class JobStatusService {

    @Autowired
    private JobStatusRepository jobStatusRepository;

    @Autowired
    private JobRepository jobRepository;

    @Autowired
    private UserRepository userRepository;

    public List<JobStatusDTO> getCommentsByJobId(Long jobId) {
        List<JobStatus> comments = jobStatusRepository.findJobStatusByJobId(jobId);
        return comments.stream().map(comment -> {
            JobStatusDTO dto = new JobStatusDTO();
            dto.setId(comment.getStatusId());
            dto.setComment(comment.getComment());
            dto.setCreatedOn(comment.getDate().toString());
            dto.setCreatedBy(comment.getCreatedPerson().getUserId());
            dto.setCreatedByName(comment.getCreatedPerson().getFullName());
            dto.setStatus(comment.getStatus());
            return dto;
        }).collect(Collectors.toList());
    }

    public JobStatusDTO addComment(CommentDTO commentDTO) {
        Job job = jobRepository.findById(commentDTO.getJobId())
                .orElseThrow(() -> new RuntimeException("Job not found"));
        JobStatus jobStatus = new JobStatus();
        jobStatus.setJobId(job);
        jobStatus.setComment(commentDTO.getComment());
        jobStatus.setCreatedPerson(userRepository.findById(commentDTO.getCreatedBy())
                .orElseThrow(() -> new RuntimeException("User not found")));
        jobStatus.setStatus(job.getCurrentStatus().getStatus().name());
        jobStatus.setSparePartId(commentDTO.getSparePartId()); // Add this
        jobStatus = jobStatusRepository.save(jobStatus);
        JobStatusDTO dto = new JobStatusDTO();
        dto.setId(jobStatus.getStatusId());
        dto.setComment(jobStatus.getComment());
        dto.setCreatedOn(jobStatus.getDate().toString());
        dto.setCreatedBy(jobStatus.getCreatedPerson().getUserId());
        dto.setCreatedByName(jobStatus.getCreatedPerson().getFullName());
        dto.setStatus(jobStatus.getStatus());
        dto.setSparePartId(jobStatus.getSparePartId()); // Add this
        return dto;
    }
}

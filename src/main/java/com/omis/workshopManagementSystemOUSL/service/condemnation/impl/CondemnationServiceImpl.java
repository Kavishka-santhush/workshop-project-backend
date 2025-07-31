package com.omis.workshopManagementSystemOUSL.service.condemnation.impl;

import com.omis.workshopManagementSystemOUSL.models.condemnation.CondemnationRequest;
import com.omis.workshopManagementSystemOUSL.models.job.Job;
import com.omis.workshopManagementSystemOUSL.models.job.JobStatus;
import com.omis.workshopManagementSystemOUSL.models.status.EStatus;
import com.omis.workshopManagementSystemOUSL.models.status.Status;
import com.omis.workshopManagementSystemOUSL.repository.condemnation.CondemnationRequestRepository;
import com.omis.workshopManagementSystemOUSL.repository.job.JobRepository;
import com.omis.workshopManagementSystemOUSL.repository.job.JobStatusRepository;
import com.omis.workshopManagementSystemOUSL.repository.user.UserRepository;
import com.omis.workshopManagementSystemOUSL.repository.status.StatusRepo;
import com.omis.workshopManagementSystemOUSL.service.condemnation.CondemnationService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class CondemnationServiceImpl implements CondemnationService {

    @Autowired
    private CondemnationRequestRepository condemnationRequestRepository;

    @Autowired
    private JobRepository jobRepository;

    @Autowired
    private StatusRepo statusRepo;

    @Autowired
    private JobStatusRepository jobStatusRepository;

    @Autowired
    private UserRepository userRepository;

    @Override
    public CondemnationRequest createRequest(Long jobId, String message, Long requestedBy) {
        Job job = jobRepository.findById(jobId)
                .orElseThrow(() -> new RuntimeException("Job not found"));

        CondemnationRequest request = new CondemnationRequest();
        request.setJob(job);
        request.setMessage(message);
        request.setApproved(null); // pending
        if(requestedBy!=null){
            userRepository.findById(requestedBy).ifPresent(request::setRequestedBy);
        }
        return condemnationRequestRepository.save(request);
    }

    @Override
    @Transactional
    public CondemnationRequest approveRequest(Long requestId) {
        CondemnationRequest request = condemnationRequestRepository.findById(requestId)
                .orElseThrow(() -> new RuntimeException("Request not found"));
        request.setApproved(true);
        request.setActionOn(LocalDateTime.now());

        // update job status to condemn
        Status condemnStatus = statusRepo.findStatusByStatus(EStatus.condemn);
        Job job = request.getJob();
        job.setCurrentStatus(condemnStatus);
        jobRepository.save(job);

        // add to job_status history
        JobStatus js = new JobStatus();
        js.setComment("Condemnation approved");
        js.setJobId(job);
        js.setStatus("condemn");
        jobStatusRepository.save(js);

        return condemnationRequestRepository.save(request);
    }

    @Override
    public CondemnationRequest rejectRequest(Long requestId) {
        CondemnationRequest request = condemnationRequestRepository.findById(requestId)
                .orElseThrow(() -> new RuntimeException("Request not found"));
        request.setApproved(false);
        request.setActionOn(LocalDateTime.now());
        return condemnationRequestRepository.save(request);
    }

    @Override
    public List<CondemnationRequest> getRequestsByJob(Long jobId) {
        return condemnationRequestRepository.findByJobJobId(jobId);
    }
}

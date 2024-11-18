package com.omis.workshopManagementSystemOUSL.repository.job;

import com.omis.workshopManagementSystemOUSL.models.job.JobStatus;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JobStatusRepository extends JpaRepository<JobStatus,Long> {
    JobStatus findTopByJobIdJobIdOrderByDateDesc(Long jobId);
}

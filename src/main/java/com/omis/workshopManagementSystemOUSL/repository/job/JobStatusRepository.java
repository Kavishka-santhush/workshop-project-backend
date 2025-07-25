package com.omis.workshopManagementSystemOUSL.repository.job;

import com.omis.workshopManagementSystemOUSL.models.job.JobStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface JobStatusRepository extends JpaRepository<JobStatus,Long> {
    JobStatus findTopByJobIdJobIdOrderByDateDesc(Long jobId);

    @Query("SELECT js FROM JobStatus js WHERE js.jobId.jobId = :jobId")
    List<JobStatus> findJobStatusByJobId(@Param("jobId") Long jobId);
}

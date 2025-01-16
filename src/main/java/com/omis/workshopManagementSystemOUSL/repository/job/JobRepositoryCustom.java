package com.omis.workshopManagementSystemOUSL.repository.job;

import com.omis.workshopManagementSystemOUSL.models.job.Job;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.LocalDateTime;
import java.util.List;

public interface JobRepositoryCustom {


    Page<Job> getAllJobsbyFilters(List<Integer> status, Integer departmentId, String sortDirection, Pageable pageable, LocalDateTime startDate, LocalDateTime endDate);

    public List<Job> getJobsAssignedToTechnicianWithFilter(List<Integer> status, Long  technicianId, String sortDirection);
}
package com.omis.workshopManagementSystemOUSL.repository.job;

import com.omis.workshopManagementSystemOUSL.models.job.Job;

import java.util.List;

public interface JobRepositoryCustom {


    List<Job> getAllJobsbyFilters(List<Integer> status, Integer departmentId, String sortDirection);

    public List<Job> getJobsAssignedToTechnicianWithFilter(List<Integer> status, Long  technicianId, String sortDirection);
}
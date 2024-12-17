package com.omis.workshopManagementSystemOUSL.repository.job;

import com.omis.workshopManagementSystemOUSL.models.job.Job;

import java.util.List;

public interface JobRepositoryCustom {


    List<Job> findByFilter(List<String> status, Integer departmentId, String sortDirection);

    public List<Job> findJobsAssignedToTechnicianWithFilter(List<String> status,Long  technicianId,String sortDirection);
}
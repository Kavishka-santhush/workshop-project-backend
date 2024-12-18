package com.omis.workshopManagementSystemOUSL.service.job;

import com.omis.workshopManagementSystemOUSL.models.job.Job;
import com.omis.workshopManagementSystemOUSL.models.job.JobStatus;
import com.omis.workshopManagementSystemOUSL.payload.request.job_creation_request.JobCreationDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.item.ItemShortDetailsDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.job_responce.FullJobDetailsDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.job_responce.JobResponseDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.job_responce.JobResponseShortDTO;
import org.springframework.stereotype.Service;

import java.util.List;


public interface JobService {
    List<Job> getAllJobs();

    JobResponseDTO createJob(JobCreationDTO dto);

    Job createJobTest(JobCreationDTO dto);

    List<JobResponseShortDTO> getAllJobsByCreatedPerson();

    List<JobResponseShortDTO> getAllJobsByDepartmentId();

    String changeJobStatusByJobRefNo(Long jobRefNo, String status);

    List<JobResponseShortDTO> getAllJobsByCurrentStatus(String status);

    String assignTechnicianToJob(Long jobRefNo, Long technicianId);

    String unassignTechnicianFromJob(Long jobRefNo);

    List<JobResponseShortDTO> getAllJobsByCurrentStatuses(List<String> statuses);

    List<JobResponseShortDTO> getAllJobsByCurrentStatusesAndDepartmentId(String status);

    List<JobResponseShortDTO> findByFilters(List<String> status, Integer departmentId, String sortDirection);

    FullJobDetailsDTO getFullJobDetails(Long jobRefNo);

    List<ItemShortDetailsDTO> getSparePartsByJobId(Long jobId);

    List<JobResponseShortDTO> findJobsAssignedToTechnicianWithFilter(List<String> status,String sortDirection);

    List<JobResponseShortDTO> getAllJobsByDepartmentIdByFilters(List<String> status, String sortDirection);
}

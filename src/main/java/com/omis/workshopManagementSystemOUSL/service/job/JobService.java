package com.omis.workshopManagementSystemOUSL.service.job;

import com.omis.workshopManagementSystemOUSL.models.job.Job;
import com.omis.workshopManagementSystemOUSL.models.status.Status;
import com.omis.workshopManagementSystemOUSL.payload.request.job_creation_request.JobCreationDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.item.ItemSpareShortDetailsDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.job_responce.FullJobDetailsDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.job_responce.JobResponseDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.job_responce.JobResponseShortDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.LocalDateTime;
import java.util.List;


public interface JobService {
    List<Job> getAllJobs();

    JobResponseDTO createJob(JobCreationDTO dto);

    Job createJobTest(JobCreationDTO dto);

    List<JobResponseShortDTO> getAllJobsByCreatedPerson();

    List<JobResponseShortDTO> getAllJobsByDepartmentId();

    Status changeJobStatusByJobRefNo(Long jobRefNo, int statusId);

//    List<JobResponseShortDTO> getAllJobsByCurrentStatus(String status);

    String assignTechnicianToJob(Long jobRefNo, Long technicianId);

    String unassignTechnicianFromJob(Long jobRefNo);

//    List<JobResponseShortDTO> getAllJobsByCurrentStatuses(List<String> statuses);

    List<JobResponseShortDTO> getAllJobsByCurrentStatusesAndDepartmentId(String status);

    Page<JobResponseShortDTO> findByFilters(List<Integer> status, Integer departmentId, String sortDirection, Pageable pageable, LocalDateTime startDate, LocalDateTime endDate, Long jobNo);

    FullJobDetailsDTO getFullJobDetails(Long jobRefNo);

    List<ItemSpareShortDetailsDTO> getSparePartsByJobId(Long jobId);

    Page<JobResponseShortDTO> findJobsAssignedToTechnicianWithFilter(List<Integer> status, String sortDirection, Pageable pageable, LocalDateTime startDate, LocalDateTime endDate, Long jobNo);

    void updateDueDate(Long jobId, String newDueDate) throws Exception;

    Page<JobResponseShortDTO> getAllJobsByDepartmentIdByFilters(List<Integer> status, String sortDirection, Pageable pageable, LocalDateTime startDate, LocalDateTime endDate, Long jobNo);

    Page<JobResponseShortDTO> getJobsByItemOwnerId(List<Integer> status, String sortDirection, Pageable pageable, LocalDateTime startDate, LocalDateTime endDate, Long jobNo);
    boolean softDeleteJob(Long jobId);

    String updateJobRemarks(Long jobId, String remarks);
}

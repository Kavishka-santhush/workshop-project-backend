package com.omis.workshopManagementSystemOUSL.controller;

import com.omis.workshopManagementSystemOUSL.models.job.Job;
import com.omis.workshopManagementSystemOUSL.models.status.Status;
import com.omis.workshopManagementSystemOUSL.payload.request.job_creation_request.JobCreationDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.item.ItemSpareShortDetailsDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.job_responce.FullJobDetailsDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.job_responce.JobResponseDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.job_responce.JobResponseShortDTO;
import com.omis.workshopManagementSystemOUSL.repository.job.JobRepository;
import com.omis.workshopManagementSystemOUSL.service.job.JobService;
import com.omis.workshopManagementSystemOUSL.wrappers.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("api/v1/jobs")
//@CrossOrigin(origins = "http://localhost:5173") // Allow CORS for this specific endpoint
public class JobController {

    @Autowired
    private JobService jobService;

    @Autowired
    private JobRepository jobRepository;

    @Autowired
    private SimpMessagingTemplate messagingTemplate;

    @GetMapping
    public ResponseEntity<ApiResponse<List<Job>>> getAllJobs() {
        List<Job> jobs = jobService.getAllJobs(); // Assuming you have a jobService to fetch jobs
        ApiResponse<List<Job>> response = new ApiResponse<>(HttpStatus.OK.value(), "Jobs fetched successfully", jobs);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping("/{JobId}")
    public ResponseEntity<ApiResponse<FullJobDetailsDTO>> getFullJobDetails(@PathVariable Long JobId) {
        ApiResponse<FullJobDetailsDTO> response = new ApiResponse<>(HttpStatus.OK.value(), "Job found successfully ", jobService.getFullJobDetails(JobId));
        return new ResponseEntity<>(response, HttpStatus.OK);
    }


    @GetMapping("/createdPerson")
    public ResponseEntity<ApiResponse<List<JobResponseShortDTO>>> getAllJobsByCreatedPersonId() {
        List<JobResponseShortDTO> jobs = jobService.getAllJobsByCreatedPerson();
        ApiResponse<List<JobResponseShortDTO>> response = new ApiResponse<>(HttpStatus.OK.value(), "Jobs fetched successfully", jobs);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }


    @GetMapping("/byDepartment")
    public ResponseEntity<ApiResponse<List<JobResponseShortDTO>>> getAllJobsByDepartmentId() {
        List<JobResponseShortDTO> jobs = jobService.getAllJobsByDepartmentId();
        ApiResponse<List<JobResponseShortDTO>> response = new ApiResponse<>(HttpStatus.OK.value(), "Jobs fetched successfully", jobs);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping("/byDepartmentAndCurrentStatus")
    public ResponseEntity<ApiResponse<List<JobResponseShortDTO>>> getAllJobsByDepartmentIdAndCurrentStatus(@RequestParam String status) {
        List<JobResponseShortDTO> jobs = jobService.getAllJobsByCurrentStatusesAndDepartmentId(status);
        ApiResponse<List<JobResponseShortDTO>> response = new ApiResponse<>(HttpStatus.OK.value(), "Jobs fetched successfully", jobs);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

//    @GetMapping("/byStatus")
//    public ResponseEntity<ApiResponse<List<JobResponseShortDTO>>> getAllJobsByCurrentStatus(@RequestParam String status) {
//        List<JobResponseShortDTO> jobs = jobService.getAllJobsByCurrentStatus(status);
//        ApiResponse<List<JobResponseShortDTO>> response = new ApiResponse<>(HttpStatus.OK.value(), "Jobs fetched successfully", jobs);
//        return new ResponseEntity<>(response, HttpStatus.OK);
//    }


//    @GetMapping("/byStatuses")
//    public ResponseEntity<ApiResponse<List<JobResponseShortDTO>>> getAllJobsByCurrentStatuses(@RequestParam List<String> statuses) {
//        List<JobResponseShortDTO> jobs = jobService.getAllJobsByCurrentStatuses(statuses);
//        ApiResponse<List<JobResponseShortDTO>> response = new ApiResponse<>(HttpStatus.OK.value(), "Jobs fetched successfully", jobs);
//        return new ResponseEntity<>(response, HttpStatus.OK);
//    }

    @GetMapping("/spareParts/{jobId}")
    public ResponseEntity<ApiResponse<List<ItemSpareShortDetailsDTO>>> getAllSpareParts(@PathVariable Long jobId) {
        List<ItemSpareShortDetailsDTO> spareParts = jobService.getSparePartsByJobId(jobId);
        ApiResponse<List<ItemSpareShortDetailsDTO>> response = new ApiResponse<>(HttpStatus.OK.value(), "spareParts fetched successfully", spareParts);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping("/getByFilter")
    public ResponseEntity<ApiResponse<Page<JobResponseShortDTO>>> filterJobs(
            @RequestParam(required = false) List<Integer> status,
            @RequestParam(required = false) Integer departmentId,
            @RequestParam(defaultValue = "desc") String sortDirection,
            @RequestParam(required = false) Long jobNo,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endDate,
            Pageable pageable) {  // Add Pageable to handle pagination

        // Fetch filtered jobs with pagination
        Page<JobResponseShortDTO> jobsPage = jobService.findByFilters(status, departmentId, sortDirection, pageable, startDate, endDate,jobNo);

        // Create the API response with the paginated data
        ApiResponse<Page<JobResponseShortDTO>> response = new ApiResponse<>(
                HttpStatus.OK.value(), "Jobs fetched successfully", jobsPage
        );

        // Return the response
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping("/getJobsOfDepartment")
    public ResponseEntity<ApiResponse<Page<JobResponseShortDTO>>> getJobsOfDepartment
            (@RequestParam(required = false) List<Integer> status,
             @RequestParam(defaultValue = "desc") String sortDirection,
             @RequestParam(required = false) Long jobNo,
             @RequestParam(required = false) LocalDateTime startDate,
             @RequestParam(required = false) LocalDateTime endDate,
             Pageable pageable) {

        Page<JobResponseShortDTO> jobsPage = jobService.getAllJobsByDepartmentIdByFilters(status, sortDirection, pageable, startDate, endDate,jobNo);
        ApiResponse<Page<JobResponseShortDTO>> response = new ApiResponse<>(HttpStatus.OK.value(), "Jobs fetched successfully", jobsPage);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    //fetch jobs according to assigned technician
    @GetMapping("/byAssignedTechnician")
    public ResponseEntity<ApiResponse<Page<JobResponseShortDTO>>> filterJobs
    (  @RequestParam(required = false) List<Integer> status,
       @RequestParam(defaultValue = "desc") String sortDirection,
       @RequestParam(required = false) Long jobNo,
       @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate,
       @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endDate,
       Pageable pageable) {
        Page<JobResponseShortDTO> jobs = jobService.findJobsAssignedToTechnicianWithFilter(status, sortDirection, pageable, startDate, endDate,jobNo );
        ApiResponse<Page<JobResponseShortDTO>> response = new ApiResponse<>(HttpStatus.OK.value(), "Jobs fetched successfully", jobs);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    //fetch jobs according to assigned technician
    @GetMapping("/byItemOwner")
    public ResponseEntity<ApiResponse<Page<JobResponseShortDTO>>> getJobsByItemOwner
    (  @RequestParam(required = false) List<Integer> status,
       @RequestParam(defaultValue = "desc") String sortDirection,
       @RequestParam(required = false) Long jobNo,
       @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate,
       @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endDate,
       Pageable pageable) {
        Page<JobResponseShortDTO> jobs = jobService.getJobsByItemOwnerId(status, sortDirection, pageable, startDate, endDate,jobNo );
        ApiResponse<Page<JobResponseShortDTO>> response = new ApiResponse<>(HttpStatus.OK.value(), "Jobs fetched successfully", jobs);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }


    @PostMapping
    public ResponseEntity<ApiResponse<String>> createJob(@RequestBody JobCreationDTO jobCreationDTO) {
        JobResponseDTO job = jobService.createJob(jobCreationDTO);
        ApiResponse<String> response = new ApiResponse<>(HttpStatus.CREATED.value(), "Job id : " + job.getJobId() + " created successfully", null); // No job data, just a message
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PutMapping("/changeStatus")
    public ResponseEntity<ApiResponse<Status>> changeJobStatus(@RequestParam Long jobId, @RequestParam int statusId) {
        try {
            // Attempt to change the job status
            Status status = jobService.changeJobStatusByJobRefNo(jobId, statusId);
            String message = "Job status changed successfully to " + status.getStatus();
            ApiResponse<Status> response = new ApiResponse<>(HttpStatus.OK.value(), message, status);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            // Handle specific runtime exceptions with appropriate messages
            String errorMessage = "Error changing job status: " + e.getMessage();
            ApiResponse<Status> response = new ApiResponse<>(HttpStatus.BAD_REQUEST.value(), errorMessage, null);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        } catch (Exception e) {
            // Handle unexpected exceptions
            String errorMessage = "An unexpected error occurred while changing job status.";
            ApiResponse<Status> response = new ApiResponse<>(HttpStatus.INTERNAL_SERVER_ERROR.value(), errorMessage, null);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }


    @PutMapping("/changeDueDate")
    public ResponseEntity<String> changeDueDate(@RequestParam Long jobId, @RequestParam(required = false) String newDueDate) {
        try {
            if (newDueDate == null || newDueDate.isEmpty()) {
                // Clear the due date if null or empty
                jobService.updateDueDate(jobId, null); // Pass null to set due date to NULL in the database
                return ResponseEntity.ok("Due date cleared successfully.");
            } else {
                // Update the due date if valid date is provided
                jobService.updateDueDate(jobId, newDueDate);
                return ResponseEntity.ok("Due date updated successfully.");
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Failed to update due date.");
        }
    }


    @PostMapping("/assignTechnician")
    public ResponseEntity<ApiResponse<String>> assignTechnicianToJob(@RequestParam Long jobId, @RequestParam Long technicianId) {
        String result = jobService.assignTechnicianToJob(jobId, technicianId);

        String message = "technician " + result + " assigned successfully";

        ApiResponse<String> response = new ApiResponse<>(HttpStatus.OK.value(), message, result);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PostMapping("/unAssignTechnician")
    public ResponseEntity<ApiResponse<String>> assignTechnicianToJob(@RequestParam Long jobId) {
        String message = jobService.unassignTechnicianFromJob(jobId);

        ApiResponse<String> response = new ApiResponse<>(HttpStatus.OK.value(), message, null);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteJob(@PathVariable Long id) {
        boolean isDeleted = jobService.softDeleteJob(id);
        if (isDeleted) {
            return ResponseEntity.ok(new ApiResponse<>(HttpStatus.OK.value(), "Job deleted successfully", null));
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(HttpStatus.NOT_FOUND.value(), "Job not found", null));
        }
    }

    @PutMapping("/addJobRemarks")
    public ResponseEntity<ApiResponse<String>> addJobRemarks(@RequestParam Long jobId, @RequestParam String remarks) {
        String message = jobService.updateJobRemarks(jobId, remarks);
        ApiResponse<String> response = new ApiResponse<>(HttpStatus.OK.value(), message, null);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }


}

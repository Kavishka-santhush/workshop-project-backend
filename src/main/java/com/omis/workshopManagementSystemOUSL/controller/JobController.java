package com.omis.workshopManagementSystemOUSL.controller;

import com.omis.workshopManagementSystemOUSL.models.job.Job;
import com.omis.workshopManagementSystemOUSL.payload.request.job_creation_request.JobCreationDTO;
import com.omis.workshopManagementSystemOUSL.payload.request.supplier_request.SupplierRequestDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.job_responce.JobResponseDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.supplier_response.SupplierResponseDTO;
import com.omis.workshopManagementSystemOUSL.repository.job.JobRepository;
import com.omis.workshopManagementSystemOUSL.service.job.JobService;
import com.omis.workshopManagementSystemOUSL.service.job.impl.JobServiceImple;
import com.omis.workshopManagementSystemOUSL.wrappers.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;



@CrossOrigin(origins = "http://localhost:5173/")
@RestController
@RequestMapping("api/v1/jobs")
public class JobController {

       @ExceptionHandler(ResponseStatusException.class)
        public ResponseEntity<Map<String, Object>> handleResponseStatusException(ResponseStatusException ex) {
            Map<String, Object> response = new HashMap<>();
            response.put("status", ex.getStatusCode().value());
            response.put("error", ex.getReason());
            response.put("message", ex.getMessage());
            response.put("timestamp", LocalDateTime.now());
            // Add any additional fields if needed
            return ResponseEntity.status(ex.getStatusCode()).body(response);
        }


       @Autowired
    private JobService jobService;

    @Autowired
    private JobRepository jobRepository;

    @GetMapping
    public ResponseEntity<ApiResponse<List<Job>>> getAllJobs() {
        List<Job> jobs = jobService.getAllJobs(); // Assuming you have a jobService to fetch jobs
        ApiResponse<List<Job>> response = new ApiResponse<>(HttpStatus.OK.value(), "Jobs fetched successfully", jobs);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }


//    @PostMapping
////    public JobResponseDTO createJob(@RequestBody JobCreationDTO jobCreationDTO) {
////        return jobService.createJob(jobCreationDTO);
////    }

    @PostMapping
    public ResponseEntity<ApiResponse<String>> createJob(@RequestBody JobCreationDTO jobCreationDTO) {
        JobResponseDTO job = jobService.createJob(jobCreationDTO);
        ApiResponse<String> response = new ApiResponse<>(HttpStatus.CREATED.value(), "Job id : "+job.getJobId()+" created successfully", null); // No job data, just a message
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }


//    @PostMapping("/create")
//    public ResponseEntity<?> createJob(@RequestBody JobCreationDTO jobCreationDTO) {
//        JobResponseDTO job = jobService.createJob(jobCreationDTO);
//        ApiResponse<JobResponseDTO> response = new ApiResponse<>(
//                job, "Supplier Added Successfully."
//        );
//        return ResponseEntity.ok(response);
//    }

//    @PostMapping
//    public Job createJob(@RequestBody JobCreationDTO jobCreationDTO) {
//        return jobService.createJobTest(jobCreationDTO);
//    }
}

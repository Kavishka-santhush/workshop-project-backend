package com.omis.workshopManagementSystemOUSL.controller;

import com.omis.workshopManagementSystemOUSL.models.job.Job;
import com.omis.workshopManagementSystemOUSL.payload.request.job_creation_request.JobCreationDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.job_responce.JobResponseDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.job_responce.JobResponseShortDTO;
import com.omis.workshopManagementSystemOUSL.repository.job.JobRepository;
import com.omis.workshopManagementSystemOUSL.service.job.JobService;
import com.omis.workshopManagementSystemOUSL.service.job.impl.JobServiceImple;
import com.omis.workshopManagementSystemOUSL.wrappers.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/jobs")
//@CrossOrigin(origins = "http://localhost:5173") // Allow CORS for this specific endpoint
public class JobController {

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




    @PostMapping
    public ResponseEntity<ApiResponse<String>> createJob(@RequestBody JobCreationDTO jobCreationDTO) {
        JobResponseDTO job = jobService.createJob(jobCreationDTO);
        ApiResponse<String> response = new ApiResponse<>(HttpStatus.CREATED.value(), "Job id : "+job.getJobId()+" created successfully", null); // No job data, just a message
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }




//    @PostMapping
//    public Job createJob(@RequestBody JobCreationDTO jobCreationDTO) {
//        return jobService.createJobTest(jobCreationDTO);
//    }
    //    @PostMapping
////    public JobResponseDTO createJob(@RequestBody JobCreationDTO jobCreationDTO) {
////        return jobService.createJob(jobCreationDTO);
////    }

}

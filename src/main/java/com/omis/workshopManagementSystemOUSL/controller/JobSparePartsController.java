package com.omis.workshopManagementSystemOUSL.controller;

import com.omis.workshopManagementSystemOUSL.models.job.JobSparePart;
import com.omis.workshopManagementSystemOUSL.service.job.JobSparePartsService;
import com.omis.workshopManagementSystemOUSL.wrappers.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/api/v1/spareParts")
@CrossOrigin
public class JobSparePartsController {

    @Autowired
    JobSparePartsService jobSparePartsService;

    @PostMapping("/assignItems")
    public ResponseEntity<ApiResponse<List<JobSparePart>>> assignItemToJob(@RequestBody List<JobSparePart> jobSpareParts) {


        List<JobSparePart> result = jobSparePartsService.addSpareParts(jobSpareParts);

        String message = "success";

        ApiResponse<List<JobSparePart>> response = new ApiResponse<>(HttpStatus.OK.value(), message, result);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

}

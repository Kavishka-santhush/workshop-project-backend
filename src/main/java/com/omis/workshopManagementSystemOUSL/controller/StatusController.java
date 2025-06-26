package com.omis.workshopManagementSystemOUSL.controller;


import com.omis.workshopManagementSystemOUSL.models.status.Status;
import com.omis.workshopManagementSystemOUSL.payload.response.job_responce.AcknowledgementDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.job_responce.FullJobDetailsDTO;
import com.omis.workshopManagementSystemOUSL.service.Status.StatusService;
import com.omis.workshopManagementSystemOUSL.wrappers.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("api/v1/status")
public class StatusController {

    @Autowired
    private StatusService statusService;

    @GetMapping()
    public ResponseEntity< ApiResponse<List<Status>>> getStatusByRole() {
        List<Status> result = statusService.getStatusAccordingToRole();
        ApiResponse<List<Status>> apiResponse = new ApiResponse<>(HttpStatus.OK.value(),"success",result);
        return new ResponseEntity<>(apiResponse,HttpStatus.OK);

    }

    @GetMapping("getAcknowledgement/{jobId}")
    public ResponseEntity<ApiResponse<AcknowledgementDTO>> getStatusByJob(@PathVariable Long jobId) {
        AcknowledgementDTO acknowledgement = statusService.getAcknowledgementDetails(jobId);
        ApiResponse<AcknowledgementDTO> apiResponse = new ApiResponse<>(HttpStatus.OK.value(),"success",acknowledgement);
        return new ResponseEntity<>(apiResponse,HttpStatus.OK);
    }

    @PostMapping("/cancelAcknowledgement")
    public ResponseEntity<ApiResponse<String>> cancelAcknowledgement(@RequestParam Long jobId) {
        String message = statusService.cancelAcknowledgement(jobId);
        ApiResponse<String> response = new ApiResponse<>(HttpStatus.OK.value(),message,null);
        return new ResponseEntity<>(response,HttpStatus.OK);
    }




}

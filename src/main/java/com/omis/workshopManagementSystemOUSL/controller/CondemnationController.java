package com.omis.workshopManagementSystemOUSL.controller;

import com.omis.workshopManagementSystemOUSL.models.condemnation.CondemnationRequest;
import com.omis.workshopManagementSystemOUSL.dto.CondemnationRequestDTO;
import com.omis.workshopManagementSystemOUSL.service.condemnation.CondemnationService;
import com.omis.workshopManagementSystemOUSL.wrappers.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/condemnations")
@CrossOrigin(origins = "*")
public class CondemnationController {

    @Autowired
    private CondemnationService condemnationService;

    private CondemnationRequestDTO toDTO(CondemnationRequest r){
        return new CondemnationRequestDTO(
                r.getId(),
                r.getMessage(),
                r.getApproved(),
                r.getRequestedBy()!=null ? r.getRequestedBy().getUserId() : null,
                r.getRequestedBy()!=null ? r.getRequestedBy().getUserName() : null);
    }

    @PostMapping("/request")
    public ResponseEntity<ApiResponse<CondemnationRequestDTO>> createRequest(@RequestParam Long jobId,
                                                                          @RequestParam String message,
                                                                          @RequestParam Long requestedBy) {
        CondemnationRequest req = condemnationService.createRequest(jobId, message, requestedBy);
        ApiResponse<CondemnationRequestDTO> res = new ApiResponse<>(HttpStatus.CREATED.value(), "Request submitted", toDTO(req));
        return new ResponseEntity<>(res, HttpStatus.CREATED);
    }

    @GetMapping("/job/{jobId}")
    public ResponseEntity<ApiResponse<List<CondemnationRequestDTO>>> getRequests(@PathVariable Long jobId) {
        List<CondemnationRequestDTO> dtoList = condemnationService.getRequestsByJob(jobId).stream().map(this::toDTO).toList();
        ApiResponse<List<CondemnationRequestDTO>> res = new ApiResponse<>(HttpStatus.OK.value(), "Fetched", dtoList);
        return ResponseEntity.ok(res);
    }

    @PutMapping("/{id}/approve")
    public ResponseEntity<ApiResponse<CondemnationRequestDTO>> approve(@PathVariable Long id) {
        CondemnationRequest req = condemnationService.approveRequest(id);
        ApiResponse<CondemnationRequestDTO> res = new ApiResponse<>(HttpStatus.OK.value(), "Approved", toDTO(req));
        return ResponseEntity.ok(res);
    }

    @PutMapping("/{id}/reject")
    public ResponseEntity<ApiResponse<CondemnationRequestDTO>> reject(@PathVariable Long id) {
        CondemnationRequest req = condemnationService.rejectRequest(id);
        ApiResponse<CondemnationRequestDTO> res = new ApiResponse<>(HttpStatus.OK.value(), "Rejected", toDTO(req));
        return ResponseEntity.ok(res);
    }
}

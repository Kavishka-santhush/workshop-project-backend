package com.omis.workshopManagementSystemOUSL.controller;

import com.omis.workshopManagementSystemOUSL.models.job.JobSparePart;
import com.omis.workshopManagementSystemOUSL.payload.request.SparePartDTO;
import com.omis.workshopManagementSystemOUSL.payload.request.CommentDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.item_creation_response.ItemResponseDTO;
import com.omis.workshopManagementSystemOUSL.service.job.JobSparePartsService;
import com.omis.workshopManagementSystemOUSL.service.job.impl.JobStatusService;
import com.omis.workshopManagementSystemOUSL.wrappers.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping(value = "/api/v1/spareParts")
public class JobSparePartsController {

    @Autowired
    private JobSparePartsService jobSparePartsService;

    @Autowired
    private JobStatusService jobStatusService;

    @PostMapping("/assignItems")
    public ResponseEntity<ApiResponse<List<JobSparePart>>> assignItemToJob(@RequestBody List<SparePartDTO> jobSparePartDTOs) {
        try {
            if (jobSparePartDTOs == null || jobSparePartDTOs.isEmpty()) {
                return new ResponseEntity<>(
                        new ApiResponse<>(HttpStatus.BAD_REQUEST.value(), "No spare parts provided", null),
                        HttpStatus.BAD_REQUEST
                );
            }

            List<JobSparePart> jobSpareParts = jobSparePartDTOs.stream().map(dto -> {
                JobSparePart jsp = new JobSparePart();
                jsp.setJobId(dto.getJobId());
                jsp.setItemId(dto.getItemId());
                return jsp;
            }).collect(Collectors.toList());

            List<JobSparePart> result = jobSparePartsService.addSpareParts(jobSpareParts);

            Long createdBy = jobSparePartDTOs.get(0).getCreatedBy();
            for (int i = 0; i < jobSparePartDTOs.size(); i++) {
                SparePartDTO dto = jobSparePartDTOs.get(i);
                JobSparePart savedJsp = result.get(i);
                CommentDTO commentDTO = new CommentDTO();
                commentDTO.setJobId(dto.getJobId());
                commentDTO.setComment("Spare part " + dto.getItemName() + " added");
                commentDTO.setCreatedBy(createdBy);
                commentDTO.setSparePartId(savedJsp.getId()); // Set sparePartId
                jobStatusService.addComment(commentDTO);
            }

            ApiResponse<List<JobSparePart>> response = new ApiResponse<>(
                    HttpStatus.OK.value(),
                    "Spare parts assigned successfully",
                    result
            );
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (Exception e) {
            ApiResponse<List<JobSparePart>> response = new ApiResponse<>(
                    HttpStatus.INTERNAL_SERVER_ERROR.value(),
                    "Error assigning spare parts: " + e.getMessage(),
                    null
            );
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    @DeleteMapping("/deleteSparePart/{id}")
    public ResponseEntity<String> deleteSparePart(@PathVariable Long id) {
        String result = jobSparePartsService.deleteSparePartsByJobId(id);
        return result.equals("success") ? ResponseEntity.ok(result) :
                ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error deleting spare part");
    }

    @PostMapping("/search")
    public ResponseEntity<ApiResponse<List<ItemResponseDTO>>> searchUserByName(@RequestParam String serialNo) {
        List<ItemResponseDTO> items = jobSparePartsService.searchNonInventoryItemBySerialNo(serialNo);
        ApiResponse<List<ItemResponseDTO>> response = new ApiResponse<>(
                HttpStatus.OK.value(),
                "Spare Parts fetched successfully",
                items
        );
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}
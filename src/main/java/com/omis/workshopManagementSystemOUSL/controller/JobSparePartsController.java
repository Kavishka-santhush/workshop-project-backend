package com.omis.workshopManagementSystemOUSL.controller;

import com.omis.workshopManagementSystemOUSL.models.job.JobSparePart;
import com.omis.workshopManagementSystemOUSL.payload.response.item_creation_response.ItemResponseDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.supplier_response.SupplierResponseDTO;
import com.omis.workshopManagementSystemOUSL.service.job.JobSparePartsService;
import com.omis.workshopManagementSystemOUSL.wrappers.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping(value = "/api/v1/spareParts")
public class JobSparePartsController {

    @Autowired
    private JobSparePartsService jobSparePartsService;

    @PostMapping("/assignItems")
    public ResponseEntity<ApiResponse<List<JobSparePart>>> assignItemToJob(@RequestBody List<JobSparePart> jobSpareParts) {


        List<JobSparePart> result = jobSparePartsService.addSpareParts(jobSpareParts);

        String message = "success";

        ApiResponse<List<JobSparePart>> response = new ApiResponse<>(HttpStatus.OK.value(), message, result);

        return new ResponseEntity<>(response, HttpStatus.OK);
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
        ApiResponse<List<ItemResponseDTO>> response = new ApiResponse<>(HttpStatus.OK.value(), "Spare Parts  fetched successfully", items);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

}

package com.omis.workshopManagementSystemOUSL.controller;


import com.omis.workshopManagementSystemOUSL.models.specification.Specification;
import com.omis.workshopManagementSystemOUSL.payload.request.specification_request.SpecificationRequestDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.api_response.ApiResponse;
import com.omis.workshopManagementSystemOUSL.payload.response.invoice.InvoiceResponseDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.specification_response.SpecificationResponseDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.supplier_response.SupplierResponseDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.type_response.TypeResponseDTO;
import com.omis.workshopManagementSystemOUSL.service.specification.imple.SpecificationServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/api/v1/Spec")
@CrossOrigin
public class SpecificationController {

    @Autowired
    SpecificationServiceImpl specificationServiceImpl;

    @GetMapping("/getAllSpecs")
    public ResponseEntity<?> getAllSpecification(Pageable pageable, @RequestParam(required = false) List<Long> itemTypeIds) {
        // Call the service method to get the mapped DTOs
        Page<SpecificationResponseDTO> allSpecs = specificationServiceImpl.getAllSpecification(pageable, itemTypeIds);
        ApiResponse<Page<SpecificationResponseDTO>  > response = new ApiResponse<>(
                allSpecs, ""
        );
        return ResponseEntity.ok().body(response);
    }

    @GetMapping("/getSpecById/{id}")
    public ResponseEntity<?> getSpecById(@PathVariable long id) {

        SpecificationResponseDTO specificationResponseDTO = specificationServiceImpl.getSpecificationById(id);
        ApiResponse<SpecificationResponseDTO> response = new ApiResponse<>(
                specificationResponseDTO, ""
        );
        return ResponseEntity.ok().body(response);
    }

    @PostMapping("/save")
    public ResponseEntity<?> saveSpecification(@RequestBody SpecificationRequestDTO specificationRequestDTO) {
        SpecificationResponseDTO specificationResponseDTO = specificationServiceImpl.saveSpecification(specificationRequestDTO);
        ApiResponse<SpecificationResponseDTO> response = new ApiResponse<>(
                specificationResponseDTO, "Specification Saved Successfully"
        );
        return ResponseEntity.ok().body(response);
    }


    @PostMapping("/update")
    public ResponseEntity<?> updateSpecification(@RequestBody SpecificationRequestDTO requestDTO) {
        SpecificationResponseDTO specificationResponseDTO = specificationServiceImpl.updateSpecification(requestDTO);
        ApiResponse<SpecificationResponseDTO> response = new ApiResponse<>(
                specificationResponseDTO, "Specification Updated Successfully"
        );
        return ResponseEntity.ok().body(response);
    }


    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteSpecification(@PathVariable Long id) {
        specificationServiceImpl.deleteSpecification(id);
        ApiResponse<SpecificationResponseDTO> response = new ApiResponse<>(
                null, "Specification Deleted Successfully"
        );
        return ResponseEntity.ok().body(response);
    }

    @PostMapping("/find")
    public ResponseEntity<?> searchSpecificationByName(@RequestParam String user_input, @RequestParam Long item_sub_type_id) {
        ApiResponse<List<SpecificationResponseDTO>> response = new ApiResponse<>(
                specificationServiceImpl.findSpecification(user_input, item_sub_type_id), ""
        );
        return ResponseEntity.ok(response);
    }

    @PostMapping("/search")
    public ResponseEntity<?> findSpecification(@RequestParam(required = false) String user_input, Pageable pageable) {
        ApiResponse<Page<SpecificationResponseDTO>> response = new ApiResponse<>(
                specificationServiceImpl.findSpecification(user_input, pageable), ""
        );
        return ResponseEntity.ok(response);
    }
}

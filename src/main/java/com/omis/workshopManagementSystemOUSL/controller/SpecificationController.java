package com.omis.workshopManagementSystemOUSL.controller;


import com.omis.workshopManagementSystemOUSL.models.specification.Specification;
import com.omis.workshopManagementSystemOUSL.payload.request.specification_request.SpecificationRequestDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.specification_response.SpecificationResponseDTO;
import com.omis.workshopManagementSystemOUSL.service.specification.imple.SpecificationServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/api/v1/Spec")
@CrossOrigin
public class SpecificationController {

    @Autowired
    SpecificationServiceImpl specificationServiceImpl;

    @GetMapping("/test")
    public String test() {
        return "test";
    }


    @GetMapping("/getAllSpecs")
    public ResponseEntity<List<SpecificationResponseDTO>> getAllSpecification() {
        // Call the service method to get the mapped DTOs
        return specificationServiceImpl.getAllSpecification();
    }

    @GetMapping("/getSpecById/{id}")
    public ResponseEntity<SpecificationResponseDTO> getSpecById(@PathVariable long id) {

        ResponseEntity<SpecificationResponseDTO> specificationResponseDTO = specificationServiceImpl.getSpecificationById(id);

        if (specificationResponseDTO == null) {
            return ResponseEntity.noContent().build(); // 204 No Content
        } else {
            return specificationResponseDTO; // 200 OK with specification
        }
    }

    @PostMapping("/save")
    public ResponseEntity<SpecificationResponseDTO> saveSpecification(@RequestBody SpecificationRequestDTO specificationRequestDTO) {

        return specificationServiceImpl.saveSpecification(specificationRequestDTO);
    }


    @PutMapping("/update/{id}")
    public ResponseEntity<SpecificationResponseDTO> updateSpecification(@PathVariable long id, @RequestBody SpecificationRequestDTO requestDTO) {
        return specificationServiceImpl.updateSpecification(id, requestDTO);
    }


    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteSpecification(@PathVariable Long id) {
        boolean isDeleted = specificationServiceImpl.deleteSpecification(id);

        if (isDeleted) {
            return ResponseEntity.ok().build();
        } else {
            return ResponseEntity.notFound().build();
        }

    }
}

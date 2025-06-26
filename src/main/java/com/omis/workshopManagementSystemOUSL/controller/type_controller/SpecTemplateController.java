package com.omis.workshopManagementSystemOUSL.controller.type_controller;

import com.omis.workshopManagementSystemOUSL.payload.request.type_request.SpecTemplateRequestDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.api_response.ApiResponse;
import com.omis.workshopManagementSystemOUSL.payload.response.type_response.SpecTemplateResponseDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.type_response.TypeResponseDTO;
import com.omis.workshopManagementSystemOUSL.service.type.SpecTemplateService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/v1/type/spec_template")
public class SpecTemplateController {

    @Autowired
    SpecTemplateService specTemplateService;

    // Get all SpecComponentTypes for a specific ItemSubType
    @PostMapping("/get")
    public ResponseEntity<?> getSpecComponentTypes(@RequestParam Long item_sub_type_id) {
        List<TypeResponseDTO> specComponentTypes = specTemplateService.getSpecComponentTypesForItemSubType(item_sub_type_id);
        ApiResponse<List<TypeResponseDTO>> response = new ApiResponse<>(specComponentTypes, "");
        return ResponseEntity.ok().body(response);
    }

    // Add a SpecComponentType to an ItemSubType
    @PostMapping("/add")
    public ResponseEntity<?> addSpecComponentTypes(@RequestBody Map<String, Object> body) {
        Long itemSubTypeId = Long.valueOf(body.get("item_sub_type_id").toString());

        // Ensure the object is a list and cast it safely
        List<?> specComponentTypeIdsRaw = (List<?>) body.get("spec_component_type_ids");
        List<Long> specComponentTypeIds = new ArrayList<>();

        for (Object id : specComponentTypeIdsRaw) {
            specComponentTypeIds.add(Long.valueOf(id.toString()));  // Convert each element to Long
        }
        specTemplateService.addSpecComponentTypesToItemSubType(itemSubTypeId, specComponentTypeIds);

        ApiResponse<List<TypeResponseDTO>> response = new ApiResponse<>(null, "Added Successfully");

        return new ResponseEntity<>(response, HttpStatus.OK);
    }


    // Remove SpecComponentTypes from an ItemSubType
    @DeleteMapping("/remove_spec_component")
    public ResponseEntity<?> removeSpecComponentTypes(@RequestBody Map<String, Object> body) {
        Long itemSubTypeId = Long.valueOf(body.get("item_sub_type_id").toString());

        // Ensure the object is a list and cast it safely
        List<?> specComponentTypeIdsRaw = (List<?>) body.get("spec_component_type_ids");
        List<Long> specComponentTypeIds = new ArrayList<>();

        for (Object id : specComponentTypeIdsRaw) {
            specComponentTypeIds.add(Long.valueOf(id.toString()));  // Convert each element to Long
        }
        specTemplateService.removeSpecComponentTypesFromItemSubType(itemSubTypeId, specComponentTypeIds);
        ApiResponse<List<TypeResponseDTO>> response = new ApiResponse<>(null, "Removed Successfully");
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    // Remove all SpecComponentTypes from an ItemSubType
    @DeleteMapping("/remove")
    public ResponseEntity<?> removeAllSpecComponentTypes(@RequestParam Long item_sub_type_id) {
        specTemplateService.removeAllSpecComponentTypesFromItemSubType(item_sub_type_id);
        ApiResponse<List<TypeResponseDTO>> response = new ApiResponse<>(null, "Removed Successfully");
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping("/get_template")
    public ResponseEntity<?> getSpecTemplateBySubTypeId(@RequestParam Long id) {
        try {
            // Fetch the SpecTemplateResponseDTO
            SpecTemplateResponseDTO specTemplateResponseDTO = specTemplateService.getSpecTemplateForItemSubType(id);

            // Prepare and return a success response
            ApiResponse<SpecTemplateResponseDTO> response = new ApiResponse<>(specTemplateResponseDTO, "Success");
            return ResponseEntity.ok().body(response);
        }
        catch (EntityNotFoundException e) {
            // Handle entity not found
            ApiResponse<SpecTemplateResponseDTO> response = new ApiResponse<>(null, "Entity Not Found");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
        catch (Exception e) {
            // Log the unexpected error for debugging
            ApiResponse<SpecTemplateResponseDTO> response = new ApiResponse<>(null, "An unexpected error occurred");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }




    // Add a SpecComponentType to an ItemSubType
    @PostMapping("/add_template")
    public ResponseEntity<?> add(@RequestBody SpecTemplateRequestDTO specTemplateRequestDTO) {

        List<TypeResponseDTO> specComponentTypes = specTemplateService.getSpecComponentTypesForItemSubType(specTemplateRequestDTO.getItem_sub_type_id());

        //Check and remove the previous records if available in database
        if (!specComponentTypes.isEmpty()) {
            specTemplateService.removeAllSpecComponentTypesFromItemSubType(specTemplateRequestDTO.getItem_sub_type_id());
        }

        SpecTemplateResponseDTO specTemplateResponseDTO = specTemplateService.setSpecTemplateForItemSubType(specTemplateRequestDTO);
        ApiResponse<SpecTemplateResponseDTO> response = new ApiResponse<>(specTemplateResponseDTO, "Added Successfully");
        return new ResponseEntity<>(response, HttpStatus.OK);
    }


}

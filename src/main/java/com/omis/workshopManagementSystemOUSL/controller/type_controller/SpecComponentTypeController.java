package com.omis.workshopManagementSystemOUSL.controller.type_controller;

import com.omis.workshopManagementSystemOUSL.payload.response.api_response.ApiResponse;
import com.omis.workshopManagementSystemOUSL.payload.response.type_response.TypeResponseDTO;
import com.omis.workshopManagementSystemOUSL.service.type.SpecComponentTypeService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/v1/type/spec_component_type")
public class SpecComponentTypeController {
    @Autowired
    SpecComponentTypeService specComponentTypeService;
    @Autowired
    private ModelMapper modelMapper;

    @GetMapping("/get_all")
    public ResponseEntity<?> getSpecComponentTypes() {
        List<TypeResponseDTO> specComponentTypes = specComponentTypeService.getAllCategories();
        ApiResponse<List<TypeResponseDTO>> response = new ApiResponse<>(specComponentTypes, "");
        return ResponseEntity.ok().body(response);
    }


    @GetMapping("/get/{id}")
    public ResponseEntity<?> getSpecComponentTypeIdsByItemSubTypeId(@PathVariable Long id) {
        List<Long> specComponentTypeIds = specComponentTypeService.getSpecComponentTypeIdsByItemSubTypeId(id);

        ApiResponse<List<Long>> response = new ApiResponse<>(specComponentTypeIds, "");
        // Return the response
        return ResponseEntity.ok().body(response);
    }


    @GetMapping("/get_count")
    public ResponseEntity<?> getCountSpecComponentTypeId(@RequestParam Long spec_component_id) {
        int numberOfRows = specComponentTypeService.getCountSpecComponentTypeId(spec_component_id);

        ApiResponse<Integer> response = new ApiResponse<>(numberOfRows, "");
        // Return the response
        return ResponseEntity.ok().body(response);
    }


    @PostMapping("/add")
    public ResponseEntity<?> setSpecComponentType(@RequestParam String category_name) {
        // Set the type using the service method
        TypeResponseDTO responseDTO = specComponentTypeService.setCategory(category_name);
        ApiResponse<TypeResponseDTO> response = new ApiResponse<>(responseDTO, "Spec Component Type Added Successfully");
        // Return the response
        return ResponseEntity.ok().body(response);
    }

    @PatchMapping("/patch")
    public ResponseEntity<?> editSpecComponentType(@RequestParam Long spec_component_type_id, @RequestParam String new_category_name) {
        // Call the service method to edit the type
        TypeResponseDTO updatedCategory = specComponentTypeService.editCategory(spec_component_type_id, new_category_name);
        ApiResponse<TypeResponseDTO> response = new ApiResponse<>(updatedCategory, "Spec Component Type Edited Successfully");
        // Return the updated type details
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @DeleteMapping("/delete")
    public ResponseEntity<?> deleteSpecComponentType(@RequestParam Long spec_component_type_id) {
        // Call the service method to delete the type and return its details
        TypeResponseDTO deletedCategory = specComponentTypeService.deleteCategory(spec_component_type_id);
        ApiResponse<TypeResponseDTO> response = new ApiResponse<>(deletedCategory, "Spec Component Type Deleted Successfully");
        // Return the deleted type details with an OK StatusService
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}

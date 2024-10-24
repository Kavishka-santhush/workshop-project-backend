package com.omis.workshopManagementSystemOUSL.controller.type_controller;

import com.omis.workshopManagementSystemOUSL.models.type.Type;
import com.omis.workshopManagementSystemOUSL.payload.response.api_response.ApiResponse;
import com.omis.workshopManagementSystemOUSL.payload.response.type_response.TypeResponseDTO;
import com.omis.workshopManagementSystemOUSL.service.type.RoleTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/category/role_type")
public class RoleTypeController extends Type {
    @Autowired
    RoleTypeService roleTypeService;

    @GetMapping("/get_all")
    public ResponseEntity<?> getRoleTypes() {
        List<TypeResponseDTO> roleTypes = roleTypeService.getAllCategories();
        ApiResponse<List<TypeResponseDTO>> response = new ApiResponse<>(
                roleTypes, ""
        );
        return ResponseEntity.ok().body(response);
    }

    @PostMapping("/add")
    public ResponseEntity<?> setRoleType(@RequestParam String category_name) {
        // Set the type using the service method
        TypeResponseDTO responseDTO = roleTypeService.setCategory(category_name);
        ApiResponse<TypeResponseDTO> response = new ApiResponse<>(
                responseDTO, "Role Type Added Successfully"
        );
        // Return the response
        return ResponseEntity.ok().body(response);
    }

    @PatchMapping("/patch")
    public ResponseEntity<?> editRoleType(@RequestParam Long role_type_id, @RequestParam String new_category_name) {
        // Call the service method to edit the type
        TypeResponseDTO updatedCategory = roleTypeService.editCategory(role_type_id, new_category_name);
        ApiResponse<TypeResponseDTO> response = new ApiResponse<>(
                updatedCategory, "Role Type Edited Successfully"
        );
        // Return the updated type details
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @DeleteMapping("/delete")
    public ResponseEntity<?> deleteRoleType(@RequestParam Long role_type_id) {
        // Call the service method to delete the type and return its details
        TypeResponseDTO deletedCategory = roleTypeService.deleteCategory(role_type_id);
        ApiResponse<TypeResponseDTO> response = new ApiResponse<>(
                deletedCategory, "Role Type Deleted Successfully"
        );
        // Return the deleted type details with an OK status
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}

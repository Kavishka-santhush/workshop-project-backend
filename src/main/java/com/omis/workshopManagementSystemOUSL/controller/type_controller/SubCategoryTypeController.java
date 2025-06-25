package com.omis.workshopManagementSystemOUSL.controller.type_controller;

import com.omis.workshopManagementSystemOUSL.payload.response.api_response.ApiResponse;
import com.omis.workshopManagementSystemOUSL.payload.response.type_response.TypeResponseDTO;
import com.omis.workshopManagementSystemOUSL.service.type.SubCategoryTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/v1/type/sub_category_type")
public class SubCategoryTypeController {
    @Autowired
    private SubCategoryTypeService subCategoryTypeService;

    @PostMapping("/get")
    public ResponseEntity<?> getSubCategoryTypes(@RequestParam Long spec_conponent_type_id) {
        List<TypeResponseDTO> SubCategoryTypes = subCategoryTypeService.getSubCategoryTypes(spec_conponent_type_id);

        ApiResponse<List<TypeResponseDTO>> response = new ApiResponse<>(
                SubCategoryTypes,
                ""
        );

        return ResponseEntity.ok(response);
    }

    @PostMapping("/find")
    public ResponseEntity<?> getSubCategoryTypesByName(@RequestParam Long spec_conponent_type_id, @RequestParam String user_input) {
        List<TypeResponseDTO> responseDTO = subCategoryTypeService.findCategoryByName(spec_conponent_type_id, user_input);

        ApiResponse<List<TypeResponseDTO>> response = new ApiResponse<>(
                responseDTO,
                ""
        );

        return ResponseEntity.ok(response);
    }

    @PostMapping("/add")
    public ResponseEntity<?> setSubCategoryType(@RequestParam Long spec_conponent_type_id, @RequestParam String category_name) {
        // Set the type using the service method
        TypeResponseDTO responseDTO = subCategoryTypeService.setCategory(spec_conponent_type_id, category_name);
        ApiResponse<TypeResponseDTO> response = new ApiResponse<>(
                responseDTO,
                "Sub Category Type Added Successfully"
        );

        return ResponseEntity.ok(response);
    }

    @PatchMapping("/patch")
    public ResponseEntity<?> editSubCategoryType(@RequestParam Long sub_category_type_id, @RequestParam String new_category_name) {
        // Call the service method to edit the type
        TypeResponseDTO updatedCategory = subCategoryTypeService.editCategory(sub_category_type_id, new_category_name);
        ApiResponse<TypeResponseDTO> response = new ApiResponse<>(
                updatedCategory,
                "Sub Category Type Edited Successfully"
        );
        // Return the updated type details
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @DeleteMapping("/delete")
    public ResponseEntity<?> deleteSubCategoryType(@RequestParam Long sub_category_type_id) {
        // Call the service method to delete the type and return its details
        TypeResponseDTO deletedCategory = subCategoryTypeService.deleteCategory(sub_category_type_id);
        ApiResponse<TypeResponseDTO> response = new ApiResponse<>(
                deletedCategory,
                "Sub Category Type Deleted Successfully"
        );
        // Return the deleted type details with an OK StatusService
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}

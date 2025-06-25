package com.omis.workshopManagementSystemOUSL.controller.type_controller;

import com.omis.workshopManagementSystemOUSL.payload.response.api_response.ApiResponse;
import com.omis.workshopManagementSystemOUSL.payload.response.type_response.TypeResponseDTO;
import com.omis.workshopManagementSystemOUSL.service.type.ItemTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/v1/type/item_type")
public class ItemTypeController {

    @Autowired
    ItemTypeService itemTypeService;

    @GetMapping("/get_all")
    public ResponseEntity<?> getItemTypes() {
        List<TypeResponseDTO> itemTypes = itemTypeService.getAllCategories();
        ApiResponse<List<TypeResponseDTO>> response = new ApiResponse<>(
                itemTypes, ""
        );
        return ResponseEntity.ok().body(response);
    }

    @PostMapping("/add")
    public ResponseEntity<?> setItemType(@RequestParam String category_name) {
        // Set the type using the service method
        TypeResponseDTO responseDTO = itemTypeService.setCategory(category_name);
        ApiResponse<TypeResponseDTO> response = new ApiResponse<>(
                responseDTO, "Item Type Added Successfully"
        );
        // Return the response
        return ResponseEntity.ok().body(response);
    }

    @PatchMapping("/patch")
    public ResponseEntity<?> editItemType(@RequestParam Long item_type_id, @RequestParam String new_category_name) {
        // Call the service method to edit the type
        TypeResponseDTO updatedCategory = itemTypeService.editCategory(item_type_id, new_category_name);
        ApiResponse<TypeResponseDTO> response = new ApiResponse<>(
                updatedCategory, "Item Type Edited Successfully"
        );
        // Return the updated type details
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @DeleteMapping("/delete")
    public ResponseEntity<?> deleteItemType(@RequestParam Long item_type_id) {
        // Call the service method to delete the type and return its details
        TypeResponseDTO deletedCategory = itemTypeService.deleteCategory(item_type_id);
        ApiResponse<TypeResponseDTO> response = new ApiResponse<>(
                deletedCategory, "Item Type Deleted Successfully"
        );
        // Return the deleted type details with an OK StatusService
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}

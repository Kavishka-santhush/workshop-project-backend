package com.omis.workshopManagementSystemOUSL.controller.type_controller;

import com.omis.workshopManagementSystemOUSL.payload.response.type_response.TypeResponseDTO;
import com.omis.workshopManagementSystemOUSL.service.type.TypeTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/category/item_type")
public class ItemTypeController {

    @Autowired
    TypeTypeService itemTypeService;

    @GetMapping("/get_all")
    public ResponseEntity<?> getItemTypes() {
        return ResponseEntity.ok().body(itemTypeService.getAllCategories());
    }

    @PostMapping("/add")
    public ResponseEntity<TypeResponseDTO> setItemType(@RequestParam String category_name) {
        // Set the type using the service method
        TypeResponseDTO responseDTO = itemTypeService.setCategory(category_name);
        // Return the response
        return ResponseEntity.ok().body(responseDTO);
    }

    @PatchMapping("/patch")
    public ResponseEntity<TypeResponseDTO> editItemType(@RequestParam Long item_type_id, @RequestParam String new_category_name) {
        // Call the service method to edit the type
        TypeResponseDTO updatedCategory = itemTypeService.editCategory(item_type_id, new_category_name);
        // Return the updated type details
        return new ResponseEntity<>(updatedCategory, HttpStatus.OK);
    }

    @DeleteMapping("/delete")
    public ResponseEntity<TypeResponseDTO> deleteItemType(@RequestParam Long item_type_id) {
        // Call the service method to delete the type and return its details
        TypeResponseDTO deletedCategory = itemTypeService.deleteCategory(item_type_id);
        // Return the deleted type details with an OK status
        return new ResponseEntity<>(deletedCategory, HttpStatus.OK);
    }
}

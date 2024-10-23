package com.omis.workshopManagementSystemOUSL.controller.category_controller;

import com.omis.workshopManagementSystemOUSL.payload.response.category_response.CategoryResponseDTO;
import com.omis.workshopManagementSystemOUSL.service.category.ItemSubTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/category/item_sub_type")
public class ItemSubTypeController {

    @Autowired
    ItemSubTypeService itemSubTypeService;

    @PostMapping("/get")
    public ResponseEntity<List<?>> getItemSubTypes(@RequestParam Long id) {
        List<CategoryResponseDTO> itemSubTypes = itemSubTypeService.getItemSubTypes(id);
        return ResponseEntity.ok(itemSubTypes);
    }

    @PostMapping("/add")
    public ResponseEntity<CategoryResponseDTO> setItemSubType(@RequestParam Long item_type_id, @RequestParam String category_name) {
        // Set the category using the service method
        CategoryResponseDTO responseDTO = itemSubTypeService.setCategory(item_type_id, category_name);
        // Return the response
        return ResponseEntity.ok().body(responseDTO);
    }

    @PatchMapping("/patch")
    public ResponseEntity<CategoryResponseDTO> editItemSubType(@RequestParam Long item_sub_type_id, @RequestParam String new_category_name) {
        // Call the service method to edit the category
        CategoryResponseDTO updatedCategory = itemSubTypeService.editCategory(item_sub_type_id, new_category_name);
        // Return the updated category details
        return new ResponseEntity<>(updatedCategory, HttpStatus.OK);
    }

    @DeleteMapping("/delete")
    public ResponseEntity<CategoryResponseDTO> deleteItemSubType(@RequestParam Long item_sub_type_id) {
        // Call the service method to delete the category and return its details
        CategoryResponseDTO deletedCategory = itemSubTypeService.deleteCategory(item_sub_type_id);
        // Return the deleted category details with an OK status
        return new ResponseEntity<>(deletedCategory, HttpStatus.OK);
    }
}

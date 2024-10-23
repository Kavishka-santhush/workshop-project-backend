package com.omis.workshopManagementSystemOUSL.controller.category_controller;

import com.omis.workshopManagementSystemOUSL.models.category.SpecComponentType;
import com.omis.workshopManagementSystemOUSL.payload.response.category_response.CategoryResponseDTO;
import com.omis.workshopManagementSystemOUSL.service.category.InvoiceTypeService;
import com.omis.workshopManagementSystemOUSL.service.category.SpecComponentTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/category/spec_component_type")
public class SpecComponentTypeController {
    @Autowired
    SpecComponentTypeService specComponentTypeService;

    @GetMapping("/get_all")
    public ResponseEntity<?> getItemTypes() {
        return ResponseEntity.ok().body(specComponentTypeService.getAllCategories());
    }

    @PostMapping("/add")
    public ResponseEntity<CategoryResponseDTO> setItemType(@RequestParam String category_name) {
        // Set the category using the service method
        CategoryResponseDTO responseDTO = specComponentTypeService.setCategory(category_name);
        // Return the response
        return ResponseEntity.ok().body(responseDTO);
    }

    @PatchMapping("/patch")
    public ResponseEntity<CategoryResponseDTO> editItemType(@RequestParam Long spec_component_type_id, @RequestParam String new_category_name) {
        // Call the service method to edit the category
        CategoryResponseDTO updatedCategory = specComponentTypeService.editCategory(spec_component_type_id, new_category_name);
        // Return the updated category details
        return new ResponseEntity<>(updatedCategory, HttpStatus.OK);
    }

    @DeleteMapping("/delete")
    public ResponseEntity<CategoryResponseDTO> deleteItemType(@RequestParam Long spec_component_type_id) {
        // Call the service method to delete the category and return its details
        CategoryResponseDTO deletedCategory = specComponentTypeService.deleteCategory(spec_component_type_id);
        // Return the deleted category details with an OK status
        return new ResponseEntity<>(deletedCategory, HttpStatus.OK);
    }
}

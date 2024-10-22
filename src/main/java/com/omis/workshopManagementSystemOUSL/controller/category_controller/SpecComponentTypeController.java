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
@RequestMapping("/category/spec_component_type")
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

    // Get all SpecComponentTypes for a specific ItemSubType
    @GetMapping("/item_sub_type/{itemSubTypeId}/spec_component_types")
    public ResponseEntity<List<SpecComponentType>> getSpecComponentTypes(@PathVariable Long itemSubTypeId) {
        List<SpecComponentType> specComponentTypes = specComponentTypeService.getSpecComponentTypesForItemSubType(itemSubTypeId);
        return ResponseEntity.ok().body(specComponentTypes);
    }

    // Add a SpecComponentType to an ItemSubType
    @PostMapping("/item_sub_type/{itemSubTypeId}/add_spec_component_type")
    public ResponseEntity<?> addSpecComponentTypes(@PathVariable Long itemSubTypeId, @RequestParam List<Long> specComponentTypeIds) {
        specComponentTypeService.addSpecComponentTypesToItemSubType(itemSubTypeId, specComponentTypeIds);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    // Remove SpecComponentTypes from an ItemSubType
    @DeleteMapping("/item_sub_type/{itemSubTypeId}/remove_spec_component_type")
    public ResponseEntity<?> removeSpecComponentTypes(@PathVariable Long itemSubTypeId, @RequestParam List<Long> specComponentTypeIds) {
        specComponentTypeService.removeSpecComponentTypesFromItemSubType(itemSubTypeId, specComponentTypeIds);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    // Remove all SpecComponentTypes from an ItemSubType
//    @DeleteMapping("/item_sub_type/{itemSubTypeId}/remove_spec_component_type")
//    public ResponseEntity<?> removeAllSpecComponentTypes(@PathVariable Long itemSubTypeId) {
//        specComponentTypeService.removeAllSpecComponentTypesFromItemSubType(itemSubTypeId);
//        return new ResponseEntity<>(HttpStatus.OK);
//    }
}

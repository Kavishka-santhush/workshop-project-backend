package com.omis.workshopManagementSystemOUSL.controller.type_controller;

import com.omis.workshopManagementSystemOUSL.payload.response.type_response.TypeResponseDTO;
import com.omis.workshopManagementSystemOUSL.service.type.TypeSubTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/category/item_sub_type")
public class ItemSubTypeController {

    @Autowired
    TypeSubTypeService itemSubTypeService;

    @PostMapping("/get")
    public ResponseEntity<List<?>> getItemSubTypes(@RequestParam Long id) {
        List<TypeResponseDTO> itemSubTypes = itemSubTypeService.getItemSubTypes(id);
        return ResponseEntity.ok(itemSubTypes);
    }

    @PostMapping("/add")
    public ResponseEntity<TypeResponseDTO> setItemSubType(@RequestParam Long item_type_id, @RequestParam String category_name) {
        // Set the type using the service method
        TypeResponseDTO responseDTO = itemSubTypeService.setCategory(item_type_id, category_name);
        // Return the response
        return ResponseEntity.ok().body(responseDTO);
    }

    @PatchMapping("/patch")
    public ResponseEntity<TypeResponseDTO> editItemSubType(@RequestParam Long item_sub_type_id, @RequestParam String new_category_name) {
        // Call the service method to edit the type
        TypeResponseDTO updatedCategory = itemSubTypeService.editCategory(item_sub_type_id, new_category_name);
        // Return the updated type details
        return new ResponseEntity<>(updatedCategory, HttpStatus.OK);
    }

    @DeleteMapping("/delete")
    public ResponseEntity<TypeResponseDTO> deleteItemSubType(@RequestParam Long item_sub_type_id) {
        // Call the service method to delete the type and return its details
        TypeResponseDTO deletedCategory = itemSubTypeService.deleteCategory(item_sub_type_id);
        // Return the deleted type details with an OK status
        return new ResponseEntity<>(deletedCategory, HttpStatus.OK);
    }
}

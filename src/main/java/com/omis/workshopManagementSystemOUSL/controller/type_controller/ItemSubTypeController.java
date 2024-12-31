package com.omis.workshopManagementSystemOUSL.controller.type_controller;

import com.omis.workshopManagementSystemOUSL.payload.response.api_response.ApiResponse;
import com.omis.workshopManagementSystemOUSL.payload.response.type_response.SubTypeResponseDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.type_response.TypeResponseDTO;
import com.omis.workshopManagementSystemOUSL.service.type.ItemSubTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.lang.reflect.Array;
import java.util.List;

@RestController
@RequestMapping("/api/v1/type/item_sub_type")
public class ItemSubTypeController {

    @Autowired
    ItemSubTypeService itemSubTypeService;

    @PostMapping("/get")
    public ResponseEntity<?> getItemSubTypes(@RequestParam Long id) {
        List<SubTypeResponseDTO> itemSubTypes = itemSubTypeService.getItemSubTypes(id);

        ApiResponse<List<SubTypeResponseDTO>> response = new ApiResponse<>(
                itemSubTypes,
                ""
        );

        return ResponseEntity.ok(response);
    }

    @PostMapping("/add")
    public ResponseEntity<?> setItemSubType(@RequestParam Long item_type_id, @RequestParam String category_name) {
        // Set the type using the service method
        TypeResponseDTO responseDTO = itemSubTypeService.setCategory(item_type_id, category_name);
        ApiResponse<TypeResponseDTO> response = new ApiResponse<>(
                responseDTO,
                "Item Subtype Added Successfully"
        );

        return ResponseEntity.ok(response);
    }


    @PostMapping("/set_naming_logic")
    public ResponseEntity<?> setNamingLogic(@RequestParam Long item_sub_type_id, @RequestParam List<Integer> naming_logic) {
        // Set the type using the service method
        TypeResponseDTO responseDTO = itemSubTypeService.setItemSubTypeNamingLogic(item_sub_type_id, naming_logic);
        ApiResponse<TypeResponseDTO> response = new ApiResponse<>(
                responseDTO,
                "Item Subtype Naming Logic Added Successfully"
        );

        return ResponseEntity.ok(response);
    }



    @PatchMapping("/patch")
    public ResponseEntity<?> editItemSubType(@RequestParam Long item_sub_type_id, @RequestParam String new_category_name) {
        // Call the service method to edit the type
        TypeResponseDTO updatedCategory = itemSubTypeService.editCategory(item_sub_type_id, new_category_name);
        ApiResponse<TypeResponseDTO> response = new ApiResponse<>(
                updatedCategory,
                "Item Subtype Edited Successfully"
        );
        // Return the updated type details
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @DeleteMapping("/delete")
    public ResponseEntity<?> deleteItemSubType(@RequestParam Long item_sub_type_id) {
        // Call the service method to delete the type and return its details
        TypeResponseDTO deletedCategory = itemSubTypeService.deleteCategory(item_sub_type_id);
        ApiResponse<TypeResponseDTO> response = new ApiResponse<>(
                deletedCategory,
                "Item Subtype Deleted Successfully"
        );
        // Return the deleted type details with an OK status
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}

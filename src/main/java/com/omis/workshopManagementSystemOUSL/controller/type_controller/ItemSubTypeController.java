package com.omis.workshopManagementSystemOUSL.controller.type_controller;

import com.omis.workshopManagementSystemOUSL.models.type.ItemSubType;
import com.omis.workshopManagementSystemOUSL.payload.request.type_request.ItemSubTypeSpecificationRequestDTO;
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

@CrossOrigin(origins = "*")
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

    @GetMapping("/get_all")
    public ResponseEntity<?> getAllItemSubTypes() {
        List<SubTypeResponseDTO> itemSubTypes = itemSubTypeService.getAllSubTypes();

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
        ApiResponse<TypeResponseDTO> response = new ApiResponse<>(responseDTO, "Item Subtype Added Successfully");

        return ResponseEntity.ok(response);
    }


    @PostMapping("/set_specification")
    public ResponseEntity<?> setSpecification(@RequestBody ItemSubTypeSpecificationRequestDTO itemSubTypeSpecificationRequestDTO) {
        // Set the type using the service method


        TypeResponseDTO responseDTO = itemSubTypeService.setItemSubTypeSpecification(itemSubTypeSpecificationRequestDTO.getItem_sub_type_id(), itemSubTypeSpecificationRequestDTO.getNaming_order(), itemSubTypeSpecificationRequestDTO.getSpec_components_order());
        ApiResponse<TypeResponseDTO> response = new ApiResponse<>(responseDTO, "Set Specification Success");

        return ResponseEntity.ok(response);
    }

    @PostMapping("/get_specification")
    public ResponseEntity<?> getSpecification(@RequestParam Long item_sub_type_id) {
        // Set the type using the service method


        ItemSubType itemSubType = itemSubTypeService.getItemSubTypeById(item_sub_type_id);

        ItemSubTypeSpecificationRequestDTO responseDTO = new ItemSubTypeSpecificationRequestDTO(itemSubType.getId(), itemSubType.getNamingLogic(), itemSubType.getSpecComponentOrder());

        ApiResponse<ItemSubTypeSpecificationRequestDTO> response = new ApiResponse<>(responseDTO, "Item Sub Type Successfully Fetched");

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
        // Return the deleted type details with an OK StatusService
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}

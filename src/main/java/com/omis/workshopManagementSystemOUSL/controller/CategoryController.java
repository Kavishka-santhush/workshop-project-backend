package com.omis.workshopManagementSystemOUSL.controller;

import com.omis.workshopManagementSystemOUSL.models.category.Category;
import com.omis.workshopManagementSystemOUSL.models.category.ItemSubType;
import com.omis.workshopManagementSystemOUSL.models.category.ItemType;
import com.omis.workshopManagementSystemOUSL.payload.request.category_request.ItemSubTypeRequestDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.category_response.CategoryResponseDTO;
import com.omis.workshopManagementSystemOUSL.service.category.ItemSubTypeService;
import com.omis.workshopManagementSystemOUSL.service.category.ItemTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/category")
public class CategoryController {

    @Autowired
    ItemTypeService itemTypeService;

    @Autowired
    ItemSubTypeService itemSubTypeService;

    @GetMapping(value = "/item_type/get_all")
    public ResponseEntity<?> getItemTypes(){
        return ResponseEntity.ok().body(itemTypeService.getAllCategories());
    }

    @PostMapping(value = "/item_type/add")
    public ResponseEntity<CategoryResponseDTO> setItemType(@RequestParam String category_name) {
        // Set the category using the service method
        CategoryResponseDTO responseDTO = itemTypeService.setCategory(category_name);
        // Return the response
        return ResponseEntity.ok().body(responseDTO);
    }

    @PostMapping(value = "/item_sub_type/get")
    public ResponseEntity<List<?>> getItemSubTypes(@RequestParam Long id) {
        List<CategoryResponseDTO> itemSubTypes = itemSubTypeService.getItemSubTypes(id);
        return ResponseEntity.ok(itemSubTypes);
    }

    @PostMapping(value = "/item_sub_type/add")
    public ResponseEntity<CategoryResponseDTO> setItemSubType(@RequestParam Long item_type_id, @RequestParam String category_name) {
        // Set the category using the service method
        CategoryResponseDTO responseDTO = itemSubTypeService.setCategory(item_type_id, category_name);
        // Return the response
        return ResponseEntity.ok().body(responseDTO);
    }

}

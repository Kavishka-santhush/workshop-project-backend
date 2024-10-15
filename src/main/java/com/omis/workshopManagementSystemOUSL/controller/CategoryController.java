package com.omis.workshopManagementSystemOUSL.controller;

import com.omis.workshopManagementSystemOUSL.payload.request.category_request.ItemSubTypeRequestDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.category_response.CategoryResponseDTO;
import com.omis.workshopManagementSystemOUSL.service.category.ItemSubTypeService;
import com.omis.workshopManagementSystemOUSL.service.category.ItemTypeService;
import org.springframework.beans.factory.annotation.Autowired;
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

    @GetMapping(value = "/get_item_types")
    public ResponseEntity<?> getItemTypes(){
        return ResponseEntity.ok().body(itemTypeService.getAllCategories());
    }

    @PostMapping(value = "/get_item_sub_types")
    public ResponseEntity<List<?>> getItemSubTypes(@RequestBody ItemSubTypeRequestDTO requestDTO) {
        List<CategoryResponseDTO> itemSubTypes = itemSubTypeService.getItemSubTypes(requestDTO);
        return ResponseEntity.ok(itemSubTypes);
    }

}

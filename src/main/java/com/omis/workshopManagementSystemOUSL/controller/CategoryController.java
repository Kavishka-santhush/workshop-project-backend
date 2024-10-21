package com.omis.workshopManagementSystemOUSL.controller;

import com.omis.workshopManagementSystemOUSL.models.category.ItemSubType;
import com.omis.workshopManagementSystemOUSL.models.category.ItemType;
import com.omis.workshopManagementSystemOUSL.service.category.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/category")
public class CategoryController {

    @Autowired
    CategoryService<ItemType> itemTypeService;

    @Autowired
    CategoryService<ItemSubType> itemSubTypeService;

    @GetMapping(value = "/get_item_types")
    public ResponseEntity<?> getItemTypes(){
        return ResponseEntity.ok().body(itemTypeService.getAllCategories());
    }

    @GetMapping(value = "/get_item_sub_types")
    public ResponseEntity<?> getItemSubTypes(){
        return ResponseEntity.ok().body(itemSubTypeService.getAllCategories());
    }

}

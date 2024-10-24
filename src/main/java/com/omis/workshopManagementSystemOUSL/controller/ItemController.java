package com.omis.workshopManagementSystemOUSL.controller;

import com.omis.workshopManagementSystemOUSL.models.item.Item;
import com.omis.workshopManagementSystemOUSL.models.user.User;
import com.omis.workshopManagementSystemOUSL.service.item.Imple.ItemServiceImple;
import com.omis.workshopManagementSystemOUSL.service.item.ItemService;
import com.omis.workshopManagementSystemOUSL.wrappers.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/items")
public class ItemController {

    @Autowired
    private ItemService itemService;



    @GetMapping("/search")
    public ResponseEntity<ApiResponse<List<Item>>> searchUserByName(@RequestParam String serialNo) {
        List<Item> items = itemService.searchItemByIdSerialNo(serialNo);
        ApiResponse<List<Item>> response = new ApiResponse<>(HttpStatus.OK.value(), "items fetched successfully", items);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}

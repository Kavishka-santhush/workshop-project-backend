package com.omis.workshopManagementSystemOUSL.controller;

import com.omis.workshopManagementSystemOUSL.payload.response.user_responce.UserDetailsFullDTO;
import com.omis.workshopManagementSystemOUSL.service.item.ItemUserService;
import com.omis.workshopManagementSystemOUSL.wrappers.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/v1/item-user")
public class ItemUserController {

    @Autowired
    private ItemUserService itemUserService;

    @GetMapping("/owner")
    public ResponseEntity<ApiResponse<UserDetailsFullDTO>> getCurrentOwnerByItemId(@RequestParam Long itemId) {
        UserDetailsFullDTO owner = itemUserService.getCurrentOwnerByItemId(itemId);
        ApiResponse<UserDetailsFullDTO> response = new ApiResponse<>(
                HttpStatus.OK.value(),
                owner != null ? "Owner fetched successfully" : "No owner found for item",
                owner
        );
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}
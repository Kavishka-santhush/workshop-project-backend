package com.omis.workshopManagementSystemOUSL.controller;

import com.omis.workshopManagementSystemOUSL.models.user.User;
import com.omis.workshopManagementSystemOUSL.payload.response.user_responce.UserDetailsFullDTO;
import com.omis.workshopManagementSystemOUSL.service.user.UserService;
import com.omis.workshopManagementSystemOUSL.wrappers.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

//@CrossOrigin(origins = "http://localhost:5173/")
@RestController
@RequestMapping("api/v1/users")
public class UserController {

    @Autowired
    UserService userService;

    @PostMapping("/search")
    public ResponseEntity<ApiResponse<List<User>>> searchUserByName(@RequestParam String name) {
        List<User> users = userService.findByFullNameContainingIgnoreCase(name);
        ApiResponse<List<User>> response = new ApiResponse<>(HttpStatus.OK.value(), "users fetched successfully", users);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping("/{roleId}")
    public ResponseEntity<ApiResponse<List<User>>> getUserByRoleId(@PathVariable int roleId, @RequestParam String username) {
        List<User> users = userService.searchUserByUserNameAndRoleId(username, roleId);
        ApiResponse<List<User>> response = new ApiResponse<>(HttpStatus.OK.value(), "users fetched successfully", users);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping("/getPhoneNo")
    public ResponseEntity<ApiResponse<String>> getUserPhoneNo(@RequestParam Long userId) {
        String phoneNo = userService.getUserPhoneNumberByUserId(userId);
        ApiResponse<String> response = new ApiResponse<>(HttpStatus.OK.value(), "phone No fetched successfully", phoneNo);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping("/getExtensionNo")
    public ResponseEntity<ApiResponse<String>> getUserExtensionNo(@RequestParam Long userId) {
        String extensionNo = userService.getUserExtensionNumberByUserId(userId);
        ApiResponse<String> response = new ApiResponse<>(HttpStatus.OK.value(), "Extension No fetched successfully", extensionNo);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping("/getUserDetails")
    public ResponseEntity<ApiResponse<UserDetailsFullDTO>> getUserExtensionNo() {
        UserDetailsFullDTO userDetails = userService.getUserDetails();
        ApiResponse<UserDetailsFullDTO> response = new ApiResponse<>(HttpStatus.OK.value(), "error fetching user details", userDetails);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PutMapping("/updatePhoneNo")
    public ResponseEntity<ApiResponse<String>> updateUserPhoneNo(@RequestParam Long userId, @RequestParam String phoneNo) {


        int m = userService.updateUserPhoneNumber(phoneNo, userId);

        String message = "";

        if (m == 1) {
            message = "Phone number updated successfully";
        } else if (m == 0) {
            message = "Error updating phone number";
        }


        ApiResponse<String> response = new ApiResponse<>(HttpStatus.OK.value(), message, null);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }


}

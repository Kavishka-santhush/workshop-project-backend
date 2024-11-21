package com.omis.workshopManagementSystemOUSL.controller;

import com.omis.workshopManagementSystemOUSL.models.job.Job;
import com.omis.workshopManagementSystemOUSL.models.user.User;
import com.omis.workshopManagementSystemOUSL.service.user.UserService;
import com.omis.workshopManagementSystemOUSL.wrappers.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:5173/")
@RestController
@RequestMapping("api/v1/users")
public class UserController {

    @Autowired
    UserService userService;

    @GetMapping("/search")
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
}

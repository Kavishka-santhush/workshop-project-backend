package com.omis.workshopManagementSystemOUSL.controller;

import com.omis.workshopManagementSystemOUSL.models.department.Department;
import com.omis.workshopManagementSystemOUSL.models.role.ERole;
import com.omis.workshopManagementSystemOUSL.models.role.Role;
import com.omis.workshopManagementSystemOUSL.models.user.User;
import com.omis.workshopManagementSystemOUSL.payload.request.LoginRequest;
import com.omis.workshopManagementSystemOUSL.payload.request.SignupRequest;
import com.omis.workshopManagementSystemOUSL.payload.response.JwtResponse;
import com.omis.workshopManagementSystemOUSL.payload.response.MessageResponse;
import com.omis.workshopManagementSystemOUSL.repository.department.DepartmentRepository;
import com.omis.workshopManagementSystemOUSL.repository.role.RoleRepository;
import com.omis.workshopManagementSystemOUSL.repository.user.UserRepository;
import com.omis.workshopManagementSystemOUSL.security.jwt.JwtUtils;
import com.omis.workshopManagementSystemOUSL.security.services.UserDetailsImpl;
import com.omis.workshopManagementSystemOUSL.service.user.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

//@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {
    @Autowired
    AuthenticationManager authenticationManager;

    @Autowired
    UserRepository userRepository;

    @Autowired
    RoleRepository roleRepository;

    @Autowired
    PasswordEncoder encoder;

    @Autowired
    JwtUtils jwtUtils;

    @Autowired
    DepartmentRepository departmentRepository;

    @Autowired
    UserService userService;


    //login

    @PostMapping("/signin")
    public ResponseEntity<?> authenticateUser(@Valid @RequestBody LoginRequest loginRequest) {


        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequest.getUsername(), loginRequest.getPassword()));

        SecurityContextHolder.getContext().setAuthentication(authentication);
        String jwt = jwtUtils.generateJwtToken(authentication);

        UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();


        List<String> roles = userDetails.getAuthorities().stream()
                .map(item -> item.getAuthority())
                .collect(Collectors.toList());


        return ResponseEntity.ok(new JwtResponse(jwt,
                userDetails.getId(),
                userDetails.getUsername(),
                userDetails.getEmail(),
                roles));

    }

    //create new user

    @PostMapping("/signup")
    public ResponseEntity<?> registerUser(@Valid @RequestBody SignupRequest signUpRequest) {
        if (userRepository.existsByUserName(signUpRequest.getUsername())) {
            return ResponseEntity
                    .badRequest()
                    .body(new MessageResponse("Error: Username is already taken!"));
        }

        if (userRepository.existsByEmail(signUpRequest.getEmail())) {
            return ResponseEntity
                    .badRequest()
                    .body(new MessageResponse("Error: Email is already in use!"));
        }

        //get department
        Department department = departmentRepository.findById(signUpRequest.getDepartmentId()).
                orElseThrow(() -> new RuntimeException("Department not found!"));

        // Create new user's account


        User user = new User(signUpRequest.getUsername(),
                encoder.encode(signUpRequest.getPassword()),
                signUpRequest.getEmail(), department, signUpRequest.getPhoneNumber(), signUpRequest.getFullName());
        user.setExtensionNo(signUpRequest.getExtensionNumber());


        Set<String> strRoles = signUpRequest.getRole();
        Set<Role> roles = new HashSet<>();

        strRoles.forEach(role -> {
            switch (role) {
                case "manager":
                    Role mngerRole = roleRepository.findByName(ERole.ROLE_MANAGER)
                            .orElseThrow(() -> new RuntimeException("Error: Role is not found."));
                    roles.add(mngerRole);
                    break;

                case "tech":
                    Role techRole = roleRepository.findByName(ERole.ROLE_TECHNICIAN)
                            .orElseThrow(() -> new RuntimeException("Error: Role is not found."));
                    roles.add(techRole);
                    break;

                case "st-head":
                    Role stHeadRole = roleRepository.findByName(ERole.ROLE_HEAD_STAFF)
                            .orElseThrow(() -> new RuntimeException("Error: Role is not found."));
                    roles.add(stHeadRole);
                    break;

                case "st-normal":
                    Role stHeadNormalRole = roleRepository.findByName(ERole.ROLE_NORMAL_STAFF)
                            .orElseThrow(() -> new RuntimeException("Error: Role is not found."));
                    roles.add(stHeadNormalRole);
                    break;
            }
        });


        user.setRoles(roles);
        userRepository.save(user);

        return ResponseEntity.ok(new MessageResponse("User registered successfully!"));
    }

    @GetMapping("/role")
    public ResponseEntity<?> getRole() {
        return ResponseEntity.ok(userService.getUserRole());
    }
}

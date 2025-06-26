package com.omis.workshopManagementSystemOUSL.wrappers;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.omis.workshopManagementSystemOUSL.payload.request.SignupRequest;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.Set;

@Component
public class UserCreationRunner implements CommandLineRunner {

    @Value("${app.auth-service.base-url}")
    private String authServiceBaseUrl;

    @Value("${app.auth-service.signup-endpoint}")
    private String signupEndpoint;

    @Value("${app.admin.username}")
    private String adminUsername;

    @Value("${app.admin.email}")
    private String adminEmail;

    @Value("${app.admin.role}")
    private String adminRole;

    @Value("${app.admin.password}")
    private String adminPassword;

    @Value("${app.admin.department-id}")
    private int adminDepartmentId;

    @Value("${app.admin.phone-number}")
    private String adminPhoneNumber;

    @Value("${app.admin.extension-number}")
    private String adminExtensionNumber;

    @Value("${app.admin.full-name}")
    private String adminFullName;

    private final RestTemplate restTemplate;
    private final ObjectMapper objectMapper;

    public UserCreationRunner(RestTemplate restTemplate, ObjectMapper objectMapper) {
        this.restTemplate = restTemplate;
        this.objectMapper = objectMapper;
    }

    @Override
    public void run(String... args) throws Exception {
        String url = authServiceBaseUrl + signupEndpoint;

        // Create the signup request DTO
        SignupRequest signupRequest = new SignupRequest();
        signupRequest.setUsername(adminUsername);
        signupRequest.setEmail(adminEmail);
        signupRequest.setRole(Set.of(adminRole));
        signupRequest.setPassword(adminPassword);
        signupRequest.setDepartmentId(adminDepartmentId);
        signupRequest.setPhoneNumber(adminPhoneNumber);
        signupRequest.setExtensionNumber(adminExtensionNumber);
        signupRequest.setFullName(adminFullName);

        // Serialize DTO to JSON
        String jsonPayload = objectMapper.writeValueAsString(signupRequest);

        // Set headers
        HttpHeaders headers = new HttpHeaders();
        headers.set("Content-Type", "application/json");

        // Create HttpEntity
        HttpEntity<String> entity = new HttpEntity<>(jsonPayload, headers);

        // Send POST request
        try {
            ResponseEntity<String> response = restTemplate.exchange(url, HttpMethod.POST, entity, String.class);
            System.out.println("Admin user created successfully: " + response.getBody());
        } catch (Exception e) {
            System.err.println("Failed to create admin user: " + e.getMessage());
        }
    }
}
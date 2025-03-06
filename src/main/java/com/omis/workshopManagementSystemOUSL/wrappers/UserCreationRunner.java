package com.omis.workshopManagementSystemOUSL.wrappers;

import org.springframework.boot.CommandLineRunner;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpHeaders; // Correct import for Spring HttpHeaders
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.util.MultiValueMap; // Ensure you import this if needed

@Component
public class UserCreationRunner implements CommandLineRunner {

    @Override
    public void run(String... args) throws Exception {
        String url = "http://localhost:8081/api/v1/auth/signup";

        // Prepare the payload
        String jsonPayload = "{\n" +
                "  \"username\": \"admin\",\n" +
                "  \"email\": \"admin@gmail.com\",\n" +
                "  \"role\": [\"manager\"],\n" +
                "  \"password\": \"pass1234\",\n" +
                "  \"departmentId\": 1,\n" +
                "  \"phoneNumber\": \"123456111\",\n" +
                "  \"extensionNumber\": \"555\",\n" +
                "  \"fullName\": \"System Admin\"\n" +
                "}";

        // Create a RestTemplate object
        RestTemplate restTemplate = new RestTemplate();

        // Set the headers
        HttpHeaders headers = new HttpHeaders();
        headers.set("Content-Type", "application/json"); // Correct usage of set method

        // Create an HttpEntity with the JSON payload
        HttpEntity<String> entity = new HttpEntity<>(jsonPayload, headers);

        // Send the POST request
        ResponseEntity<String> response = restTemplate.exchange(url, HttpMethod.POST, entity, String.class);

        // Print the response
        System.out.println("Response: " + response.getBody());
    }
}

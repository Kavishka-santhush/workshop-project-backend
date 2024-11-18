package com.omis.workshopManagementSystemOUSL.payload.response.api_response;

import jakarta.servlet.http.HttpServletRequest;
import lombok.Getter;
import lombok.Setter;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;

@Getter
@Setter
public class ErrorResponse {
    private String error;
    private int status;
    private LocalDateTime timestamp;
    private String path;

    public ErrorResponse(String error, HttpStatus status, HttpServletRequest request) {
        this.error = error;
        this.status = status.value();
        this.timestamp = LocalDateTime.now();
        this.path = request.getRequestURI();
    }
}

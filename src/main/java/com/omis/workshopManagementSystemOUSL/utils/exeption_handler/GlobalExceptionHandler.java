package com.omis.workshopManagementSystemOUSL.utils.exeption_handler;

import com.omis.workshopManagementSystemOUSL.payload.response.api_response.ErrorResponse;
import com.omis.workshopManagementSystemOUSL.utils.exeption_handler.exceptions.ResourceNotFoundException;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrorResponse> handleIllegalArgumentException(IllegalArgumentException ex, HttpServletRequest request) {
        ErrorResponse errorResponse = new ErrorResponse(ex.getMessage(), HttpStatus.CONFLICT, request);

        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(errorResponse);
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleResourceNotFoundException(ResourceNotFoundException ex, HttpServletRequest request) {
//        ProblemDetail problemDetail = ProblemDetail.forStatus(HttpStatus.NOT_FOUND);
//        problemDetail.setDetail(ex.getMessage());

        ErrorResponse errorResponse = new ErrorResponse(ex.getMessage(), HttpStatus.CONFLICT, request);

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(errorResponse);

//        return ResponseEntity
//                .status(HttpStatus.NOT_FOUND)
//                .body(problemDetail);
    }
}


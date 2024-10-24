package com.omis.workshopManagementSystemOUSL.wrappers;


import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class ApiResponse<T> {
    private int status;
    private String message;
    private T data;
}
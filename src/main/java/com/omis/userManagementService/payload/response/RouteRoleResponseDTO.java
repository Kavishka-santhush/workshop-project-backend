package com.omis.userManagementService.payload.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
@AllArgsConstructor
@NoArgsConstructor
@Data
public class RouteRoleResponseDTO implements Serializable {
    private Long id;
    private Long categoryId;
    private String categoryName;
    private String label;
    private Boolean view;
    private Boolean add;
    private Boolean edit;
    private Boolean delete;
}

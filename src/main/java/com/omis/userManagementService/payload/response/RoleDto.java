package com.omis.userManagementService.payload.response;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * A DTO for the {@link com.omis.userManagementService.models.Role} entity
 */
@Data
@NoArgsConstructor
public class RoleDto implements Serializable {
    private  Long id;
    private  String roleName;
    private  boolean active;

}
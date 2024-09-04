package com.omis.userManagementService.payload.request;



import java.io.Serializable;

/**
 * A DTO for the {@link com.omis.userManagementService.models.Roleroute} entity
 */


public record RoleRouteDTO(Long roleId, Long routeId, Boolean view,Boolean add, Boolean edit,
                           Boolean delete) implements Serializable {
}
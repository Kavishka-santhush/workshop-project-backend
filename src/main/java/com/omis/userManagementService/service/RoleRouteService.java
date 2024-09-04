package com.omis.userManagementService.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.omis.userManagementService.models.Role;
import com.omis.userManagementService.models.Roleroute;
import com.omis.userManagementService.models.Route;
import com.omis.userManagementService.payload.request.RoleRouteDTO;
import com.omis.userManagementService.payload.response.RouteRoleResponseDTO;

import java.util.List;
import java.util.Optional;

public interface RoleRouteService {
    List<Route> getAll(Optional<Role> role) throws JsonProcessingException;

    List<Route> getSubMenu(Long rootId);

    List<Route> getAllRootLevel(Integer rootId);

    List<?> getPermissions(String routeLink, String roleName);

    Roleroute createRoleRoute(RoleRouteDTO roleRouteDTO);

    List<RouteRoleResponseDTO> getRoutePermissionByRole(Long id);

    boolean updateRoleRouteAdd(Long id, Long roleId, Boolean add);

    boolean updateRoleRouteView(Long id, Long roleId, Boolean view);

    boolean updateRoleRouteEdit(Long id, Long roleId, Boolean edit);

    boolean updateRoleRouteDelete(Long id, Long roleId, Boolean delete);
}

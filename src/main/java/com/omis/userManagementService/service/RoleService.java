package com.omis.userManagementService.service;


import com.omis.userManagementService.models.Role;
import com.omis.userManagementService.payload.response.RoleDto;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface RoleService {

    Role createRole(String roleName);

    List<RoleDto> getAllRoles();


    void activeRole(Long id, boolean active);

    Role updateRole(RoleDto roleDto);


    void deleteRole(Long id);

    List<Role> getAllActiveRoles();
}

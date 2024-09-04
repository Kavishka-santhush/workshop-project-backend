package com.omis.userManagementService.service.impl;

import com.omis.userManagementService.models.Role;
import com.omis.userManagementService.payload.response.RoleDto;
import com.omis.userManagementService.repository.CategoryRepository;
import com.omis.userManagementService.repository.RoleRepository;
import com.omis.userManagementService.repository.RolerouteRepository;
import com.omis.userManagementService.repository.RouteRepository;
import com.omis.userManagementService.service.RoleService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
public class RoleServiceImpl implements RoleService {

    private final RoleRepository roleRepository;
    private final RolerouteRepository rolerouteRepository;
    private final RouteRepository routeRepository;
    private final CategoryRepository categoryRepository;
    private final ModelMapper modelMapper;



    @Autowired
    public RoleServiceImpl(RoleRepository roleRepository, RolerouteRepository rolerouteRepository, RouteRepository routeRepository, CategoryRepository categoryRepository, ModelMapper modelMapper) {
        this.roleRepository = roleRepository;
        this.rolerouteRepository = rolerouteRepository;
        this.routeRepository = routeRepository;
        this.categoryRepository = categoryRepository;
        this.modelMapper = modelMapper;
    }

    @Override
    public Role createRole(String roleName) {
        Role role = new Role();
        role.setRolename(roleName);
        role.setActive(true);
        roleRepository.save(role);
        return role;
    }


    @Override
    public List<RoleDto> getAllRoles() {
        Sort sort = Sort.by(Sort.Order.asc("rolename"));
//        List<Role> all = roleRepository.findAllByActive(true,sort);
        List<Role> all = roleRepository.findAll(sort);

        List<RoleDto> roleDtoArrayList = new ArrayList<>();
        for (Role role : all) {
            RoleDto roleDto = new RoleDto();
            roleDto.setId(role.getId());
            roleDto.setActive(role.getActive());
            roleDto.setRoleName(role.getRolename());

            roleDtoArrayList.add(roleDto);
        }
        return roleDtoArrayList;
    }


    @Override
    public void activeRole(Long id, boolean active) {
        Optional<Role> optionalRole = roleRepository.findById(id);
        if (optionalRole.isPresent() && !id.equals(1L)) {
            Role role = optionalRole.get();
            role.setActive(active);
            roleRepository.save(role);
        }
    }

    @Override
    public Role updateRole(RoleDto roleDto) {
        Optional<Role> optionalRole = roleRepository.findById(roleDto.getId());
        if (optionalRole.isPresent()&& !roleDto.getId().equals(1L)) {
            Role role = optionalRole.get();
            role.setRolename(roleDto.getRoleName());
            role.setActive(true);
            roleRepository.save(role);
            return role;
        }
        return null;
    }

    @Override
    @Transactional
    public void deleteRole(Long id) {
        Optional<Role> optionalRole = roleRepository.findById(id);
        if (optionalRole.isPresent() && !id.equals(1L)) {
            //delete all role routes
            rolerouteRepository.deleteAllByRoleId_Id(id);
            roleRepository.deleteById(optionalRole.get().getId());
        }
    }

    @Override
    public List<Role> getAllActiveRoles() {
        Sort sort = Sort.by(Sort.Order.asc("id"));
        return roleRepository.findAllByActive(true, sort);
    }

}








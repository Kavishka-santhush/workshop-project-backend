package com.omis.userManagementService.controller;

import com.omis.userManagementService.models.Category;
import com.omis.userManagementService.models.Role;
import com.omis.userManagementService.models.Roleroute;
import com.omis.userManagementService.payload.request.RoleRouteDTO;
import com.omis.userManagementService.payload.request.RoutePermissionRequest;
import com.omis.userManagementService.payload.response.RoleDto;
import com.omis.userManagementService.payload.response.RouteRoleResponseDTO;
import com.omis.userManagementService.repository.CategoryRepository;
import com.omis.userManagementService.repository.RolerouteRepository;
import com.omis.userManagementService.repository.RouteRepository;
import com.omis.userManagementService.service.RoleService;
import com.omis.userManagementService.service.RoleRouteService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.CrossOrigin;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


@RestController
@RequestMapping(value = "/api/v1/user_management/role")
public class RoleController {

    private final RoleService roleService;
    private final RoleRouteService roleRouteService;
    private final RouteRepository routeRepository;
    private final CategoryRepository categoryRepository;
    private final RolerouteRepository rolerouteRepository;
    Logger logger = LoggerFactory.getLogger(RoleController.class);

    @Autowired
    public RoleController(RoleService roleService, RoleRouteService roleRouteService, RouteRepository routeRepository, CategoryRepository categoryRepository, RolerouteRepository rolerouteRepository) {
        this.roleService = roleService;
        this.roleRouteService = roleRouteService;
        this.routeRepository = routeRepository;
        this.categoryRepository = categoryRepository;
        this.rolerouteRepository = rolerouteRepository;
    }

    //Create Role in Database
    @PostMapping("saveRoleRoute")
    public ResponseEntity<?> saveRole(@RequestBody RoleRouteDTO roleRouteDTO) {
        try {
            Roleroute roleroute = roleRouteService.createRoleRoute(roleRouteDTO);
            return ResponseEntity.status(HttpStatus.CREATED).body(roleroute);
        } catch (Exception ex) {
            logger.error(ex.getLocalizedMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ex.getLocalizedMessage());
        }
    }

    @PostMapping("saveRole")
    public ResponseEntity<?> saveRoleRoute(@RequestBody String roleName) {
        try{
            Role role = roleService.createRole(roleName);
            return ResponseEntity.status(HttpStatus.CREATED).body(role);
        } catch (DataAccessException ex) {
            logger.error(ex.getLocalizedMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ex.getRootCause());
        }

    }
    @PutMapping("saveRole")
    public ResponseEntity<?> updateRole(@RequestBody RoleDto roleDto) {
        try{
            Role role = roleService.updateRole(roleDto);
            return ResponseEntity.status(HttpStatus.CREATED).body(role);
        } catch (DataAccessException ex) {
            logger.error(ex.getLocalizedMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ex.getRootCause());
        }

    }

    //Delete a Role
    @PutMapping("/deleteRoles")
    public ResponseEntity<Void> activeToggleRoleById(@RequestParam("id") Long id ,@RequestParam("active") boolean active ) {
        try {
            roleService.activeRole(id, active);
            return ResponseEntity.ok().build();
        } catch (EmptyResultDataAccessException e) {
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    @DeleteMapping("/deleteRoles")
    public ResponseEntity<Void> deleteRoleById(@RequestParam("id") Long id) {
        try {
            roleService.deleteRole(id);
            return ResponseEntity.ok().build();
        } catch (DataAccessException e) {
            logger.error(e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }


    // Get Role Details
    @GetMapping("/getAllRoles")
    public ResponseEntity<List<RoleDto>> getAllRoles() {
        try {
            List<RoleDto> roles = roleService.getAllRoles();
            if (roles != null) {
                return ResponseEntity.ok(roles);
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    //Get Category Details
    @GetMapping("/getAllCategoryNames")
    public ResponseEntity<List<Map<String, Object>>> getAllCategoryNames() {
        List<Category> categories = categoryRepository.findAll();
        List<Map<String, Object>> categoryInfoList = new ArrayList<>();

        for (Category category : categories) {
            Map<String, Object> categoryInfo = new HashMap<>();
            categoryInfo.put("id", category.getId());
            categoryInfo.put("categoryName", category.getCategoryName());
            categoryInfoList.add(categoryInfo);
        }

        return ResponseEntity.ok(categoryInfoList);
    }


    @GetMapping("/getAllRoutesByRole")
    public ResponseEntity<List<RouteRoleResponseDTO>> getAllRouteNames(@RequestParam("id") Long id) {
        try{
            List<RouteRoleResponseDTO> permissionDTOList = roleRouteService.getRoutePermissionByRole(id);
            return ResponseEntity.status(HttpStatus.CREATED).body(permissionDTOList);
        } catch (DataAccessException ex) {
            logger.error(ex.getLocalizedMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);
        }
    }

    @GetMapping("/getAllRolerRouteNames")
    public ResponseEntity<List<Map<String, Object>>> getAllRolerRouteNames() {
        List<Roleroute> roleroutes = rolerouteRepository.findAll();
        List<Map<String, Object>> rolerouteInfoList = new ArrayList<>();

        for (Roleroute roleroute : roleroutes) {
            Map<String, Object> rolerouteInfo = new HashMap<>();
            rolerouteInfo.put("id", roleroute.getId());
            rolerouteInfo.put("roleId", roleroute.getRoleId());
            rolerouteInfo.put("routId", roleroute.getRouteId());
            rolerouteInfo.put("active", roleroute.getActive());
            rolerouteInfo.put("add", roleroute.getAdd());
            rolerouteInfo.put("view", roleroute.getView());
            rolerouteInfo.put("edit", roleroute.getEdit());
            rolerouteInfo.put("delete", roleroute.getDelete());
            rolerouteInfoList.add(rolerouteInfo);
        }

        return ResponseEntity.ok(rolerouteInfoList);
    }



    @PutMapping("/updateRoleRoutesView/{id}/{roleId}")
    public ResponseEntity<Void> updateRoleRouteView(@RequestBody RoutePermissionRequest request, @PathVariable("id") Long id ,@PathVariable("roleId") Long roleId) {
        try {
            boolean updated = roleRouteService.updateRoleRouteView(id,roleId, request.getView());
            if (updated) {
                return ResponseEntity.ok().build();
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PutMapping("/updateRoleRoutesAdd/{id}/{roleId}")
    public ResponseEntity<Void> updateRoleRouteAdd(@RequestBody RoutePermissionRequest request, @PathVariable("id") Long id ,@PathVariable("roleId") Long roleId) {
        try {
            boolean updated = roleRouteService.updateRoleRouteAdd(id,roleId, request.getAdd());
            if (updated) {
                return ResponseEntity.ok().build();
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PutMapping("/updateRoleRouteEdit/{id}/{roleId}")
    public ResponseEntity<Void> updateRoleRouteEdit(@RequestBody RoutePermissionRequest request, @PathVariable("id") Long id,@PathVariable("roleId") Long roleId) {
        try {
            boolean updated = roleRouteService.updateRoleRouteEdit(id,roleId , request.getEdit());
            if (updated) {
                return ResponseEntity.ok().build();
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PutMapping("/updateRoleRouteDelete/{id}/{roleId}")
    public ResponseEntity<Void> updateRoleRouteDelete(@RequestBody RoutePermissionRequest request, @PathVariable("id") Long id,@PathVariable("roleId") Long roleId) {
        try {
            boolean updated = roleRouteService.updateRoleRouteDelete(id, roleId , request.getDelete());
            if (updated) {
                return ResponseEntity.ok().build();
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("get_all_active_roles")
    public ResponseEntity<?> getAllActiveRoles(){
        return ResponseEntity.ok().body(roleService.getAllActiveRoles());
    }

}

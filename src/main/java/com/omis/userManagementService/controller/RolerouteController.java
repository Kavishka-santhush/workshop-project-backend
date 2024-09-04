package com.omis.userManagementService.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.omis.userManagementService.models.Role;
import com.omis.userManagementService.models.Roleroute;
import com.omis.userManagementService.models.Route;
import com.omis.userManagementService.payload.request.RoleRouteDTO;
import com.omis.userManagementService.repository.RoleRepository;
import com.omis.userManagementService.service.RoleRouteService;
import lombok.AllArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/v1/user_management/menu")
@AllArgsConstructor
public class    RolerouteController {

    private final RoleRouteService roleRouteService;
    private final RoleRepository roleRepository;
    private final Logger logger = LoggerFactory.getLogger(RolerouteController.class);

    @GetMapping(value = "/getMenu")
    public List<Route> getAllCountries() throws JsonProcessingException {
        return roleRouteService.getAll(roleRepository.findById(1L));
//        return  roleRouteService.getAllRootLevel(null);
    }

    @GetMapping(value = "/getRoot")
    public List<Route> getRoot() {
        return roleRouteService.getAllRootLevel(null);
    }

    @GetMapping("/get_menu_by_root_id")
    public List<Route> getMenuByRootId(@RequestParam(name = "rootId") Long rootId) {
        try {
            return roleRouteService.getSubMenu(rootId);
        } catch (Exception e) {
            logger.error(e.getMessage());
//            return ResponseEntity.badRequest().body("error : Record does not exists with provided primary key or composite key.");
        }
        return null;
    }

    @GetMapping("/get_permissions")
    public List<?> getPermissions(@RequestParam(name = "role_name") String roleName) {
        try {
            return roleRouteService.getPermissions(null, roleName);
        } catch (Exception e) {
            logger.error(e.getMessage());
//            return ResponseEntity.badRequest().body("error : Record does not exists with provided primary key or composite key.");
        }
        return null;
    }




}

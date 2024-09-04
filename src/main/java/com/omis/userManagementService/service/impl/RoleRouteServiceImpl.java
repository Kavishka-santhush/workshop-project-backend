package com.omis.userManagementService.service.impl;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.omis.userManagementService.models.Role;
import com.omis.userManagementService.models.Roleroute;
import com.omis.userManagementService.models.Route;
import com.omis.userManagementService.payload.request.RoleRouteDTO;
import com.omis.userManagementService.payload.response.PermissionDTO;
import com.omis.userManagementService.payload.response.RouteRoleResponseDTO;
import com.omis.userManagementService.repository.RoleRepository;
import com.omis.userManagementService.repository.RolerouteRepository;
import com.omis.userManagementService.repository.RouteRepository;
import com.omis.userManagementService.service.RoleRouteService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@Transactional
public class RoleRouteServiceImpl implements RoleRouteService {

    @Autowired
    private RolerouteRepository rolerouteRepository;

    @Autowired
    private RouteRepository routeRepository;
    @Autowired
    private RoleRepository roleRepository;

    @Override
    public List<Route> getAll(Optional<Role> role) throws JsonProcessingException {
        List<Roleroute> roleroutesByRole = rolerouteRepository.findRolerouteByRoleIdAndActive(role, true);
        ArrayList<Route> routeArrayList = new ArrayList<>();
        for (Roleroute item : roleroutesByRole) {
            routeArrayList.add(item.getRouteId());
        }
        List<Route> routes = routeArrayList.stream()
//                .filter(menu -> Objects.isNull(menu.getParent()))
                .toList();
//        routes.stream().filter()
//        for (Route route : routes){
//            Set<Route> routeList = route.getItems();
//        }
        String json = new ObjectMapper().writeValueAsString(routes);

        System.out.println(json);
        return routes;

    }

    @Override
    public List<Route> getSubMenu(Long rootId) {
//        return routeRepository.findAllByActiveAndParent(true, routeRepository.findById(rootId));
        return null;
    }

    @Override
    public List<Route> getAllRootLevel(Integer rootId) {
//        return routeRepository.findAllByActiveAndParent(true, null);


        return null;
    }

    @Override
    public List<?> getPermissions(String routeLink, String roleName) {
        Role role = roleRepository.findByRolenameAndActive(roleName, true);
        List<Roleroute> roleroutesByRole = rolerouteRepository.findRolerouteByRoleIdAndActive(Optional.ofNullable(role), true);

        ArrayList<PermissionDTO> routeArrayList = new ArrayList<>();

        for (Roleroute item : roleroutesByRole) {
            if (Boolean.TRUE.equals(item.getRouteId().getActive())) {
                PermissionDTO permissionDTO = new PermissionDTO();
                permissionDTO.setRouteLink(item.getRouteId().getRouteLink());
                permissionDTO.setView(item.getView());
                permissionDTO.setAdd(item.getAdd());
                permissionDTO.setEdit(item.getEdit());
                permissionDTO.setDelete(item.getDelete());
                routeArrayList.add(permissionDTO);
            }
        }
        return routeArrayList;
    }

    private void updateParent(RoleRouteDTO roleRouteDTO) {

        Long parentId = roleRouteDTO.routeId();
        if (parentId == null) {
            return;
        }
        Long routeParentId = routeRepository.findById(parentId).map(Route::getParentId).orElse(null);

        while (routeParentId != null) {
            //Not allowing duplicate values
            Optional<Roleroute> availableRoleRoute = rolerouteRepository.findRolerouteByRouteId_IdAndRoleId_id(routeParentId, roleRouteDTO.roleId());
            if (availableRoleRoute.isEmpty()) {
                createRoute(new Roleroute(), roleRouteDTO, routeParentId);
            }
            parentId = routeParentId;
            routeParentId = routeRepository.findById(parentId).map(Route::getParentId).orElse(null);

        }
    }

    private boolean hasChildren(Long parentId) {
        List<Roleroute> allRoutesByParentId = rolerouteRepository.findRolerouteByRouteId_ParentId(parentId);
        for (Roleroute route :allRoutesByParentId){
            if (Boolean.FALSE.equals(route.getRouteId().getIsParent())) return true;
        }
        return false;
    }

    private Roleroute createRoute(Roleroute roleroute, RoleRouteDTO roleRouteDTO, Long routeParentId) {
        roleroute.setRoleId(roleRepository.findById(roleRouteDTO.roleId()).get());
        roleroute.setRouteId(routeRepository.findById(routeParentId).get());
        return getRoleroute(roleroute, roleRouteDTO);
    }

    private Roleroute getRoleroute(Roleroute roleroute, RoleRouteDTO roleRouteDTO) {
        roleroute.setView(roleRouteDTO.view());
        roleroute.setAdd(roleRouteDTO.add());
        roleroute.setEdit(roleRouteDTO.edit());
        roleroute.setDelete(roleRouteDTO.delete());
        roleroute.setActive(roleRouteDTO.add() || roleRouteDTO.edit() || roleRouteDTO.delete());
        rolerouteRepository.save(roleroute);
        return roleroute;
    }

    private Roleroute updateRoute(Roleroute roleroute, RoleRouteDTO roleRouteDTO) {
        return getRoleroute(roleroute, roleRouteDTO);
    }

    @Override
    public Roleroute createRoleRoute(RoleRouteDTO roleRouteDTO) {

        updateParent(roleRouteDTO);
        Optional<Roleroute> availableRoleRoute = rolerouteRepository.findRolerouteByRouteId_IdAndRoleId_id(roleRouteDTO.routeId(), roleRouteDTO.roleId());
        return availableRoleRoute.map(roleroute ->
                updateRoute(roleroute, roleRouteDTO)).orElseGet(() ->
                createRoute(new Roleroute(), roleRouteDTO, roleRouteDTO.routeId()));
    }

    @Override
    public List<RouteRoleResponseDTO> getRoutePermissionByRole(Long id) {
        Sort sort = Sort.by(Sort.Order.asc("routeId.categoryId"));
        List<Roleroute> roleroutesByRole = rolerouteRepository.findRolerouteByRoleId_Id(id,sort);
        List<Object[]> routeList = routeRepository.getFilteredRoutes(id);
        List<RouteRoleResponseDTO> routeArrayList = new ArrayList<>();
        for (Roleroute item : roleroutesByRole) {
            RouteRoleResponseDTO routeRoleResponse = new RouteRoleResponseDTO();
            routeRoleResponse.setId(item.getRouteId().getId());
            routeRoleResponse.setLabel(item.getRouteId().getLabel());
            routeRoleResponse.setCategoryId(item.getRouteId().getCategoryId().getId());
            routeRoleResponse.setCategoryName(item.getRouteId().getCategoryId().getCategoryName());
            routeRoleResponse.setView(item.getView());
            routeRoleResponse.setAdd(item.getAdd());
            routeRoleResponse.setEdit(item.getEdit());
            routeRoleResponse.setDelete(item.getDelete());
            routeArrayList.add(routeRoleResponse);
        }
        for (Object[] item : routeList) {
            RouteRoleResponseDTO routeRoleResponse = new RouteRoleResponseDTO();
            routeRoleResponse.setId((Long) item[0]);
            routeRoleResponse.setLabel((String) item[1]);
            routeRoleResponse.setCategoryId((Long) item[2]);
            routeRoleResponse.setCategoryName((String) item[3]);
            routeRoleResponse.setView(false);
            routeRoleResponse.setAdd(false);
            routeRoleResponse.setEdit(false);
            routeRoleResponse.setDelete(false);
            routeArrayList.add(routeRoleResponse);
        }
        return routeArrayList;
    }

    @Override
    public boolean updateRoleRouteAdd(Long id, Long roleId, Boolean add) {
        Optional<Roleroute> optionalRoleroute = rolerouteRepository.findRolerouteByRouteId_IdAndRoleId_id(id, roleId);
        if (optionalRoleroute.isPresent()) {
            Roleroute roleroute = optionalRoleroute.get();
            roleroute.setAdd(add != null && add);
            rolerouteRepository.save(roleroute);
            return true;
        } else {
            Roleroute roleroute = new Roleroute();
            roleroute.setAdd(add != null && add);
            roleroute.setEdit(false);
            return cx(id, roleId, add, roleroute);
        }
    }

    @Override
    public boolean updateRoleRouteView(Long id, Long roleId, Boolean view) {
        Optional<Roleroute> optionalRoleroute = rolerouteRepository.findRolerouteByRouteId_IdAndRoleId_id(id, roleId);
        if (optionalRoleroute.isPresent()) {
            Roleroute roleroute = optionalRoleroute.get();
            roleroute.setView(view != null && view);
            rolerouteRepository.save(roleroute);
            return true;
        } else {
            Roleroute roleroute = new Roleroute();
            roleroute.setView(view != null && view);
            roleroute.setAdd(false);
            roleroute.setEdit(false);
            return cx(id, roleId, view, roleroute);
        }
    }

    @Override
    public boolean updateRoleRouteEdit(Long id, Long roleId, Boolean edit) {
        Optional<Roleroute> optionalRoleroute = rolerouteRepository.findRolerouteByRouteId_IdAndRoleId_id(id, roleId);
        if (optionalRoleroute.isPresent()) {
            Roleroute roleroute = optionalRoleroute.get();
            roleroute.setEdit(edit != null && edit);
            rolerouteRepository.save(roleroute);
            return true;
        } else {
            Roleroute roleroute = new Roleroute();
            roleroute.setAdd(false);
            roleroute.setView(false);
            roleroute.setEdit(edit != null && edit);
            return cx(id, roleId, edit, roleroute);

        }
    }

    private boolean cx(Long id, Long roleId, Boolean edit, Roleroute roleroute) {
        roleroute.setDelete(false);
        roleroute.setActive(edit != null && edit);
        roleroute.setRoleId(roleRepository.findById(roleId).get());
        roleroute.setRouteId(routeRepository.findById(id).get());
        rolerouteRepository.save(roleroute);
        return true;
    }

    @Override
    public boolean updateRoleRouteDelete(Long id, Long roleId, Boolean delete) {
        Optional<Roleroute> optionalRoleroute = rolerouteRepository.findRolerouteByRouteId_IdAndRoleId_id(id, roleId);
        Roleroute roleroute;
        if (optionalRoleroute.isPresent()) {
            roleroute = optionalRoleroute.get();
            roleroute.setDelete(delete != null && delete);
        } else {
            roleroute = new Roleroute();
            roleroute.setAdd(false);
            roleroute.setView(false);
            roleroute.setEdit(false);
            roleroute.setDelete(delete != null && delete);
            roleroute.setActive(delete != null && delete);
            roleroute.setRoleId(roleRepository.findById(roleId).get());
            roleroute.setRouteId(routeRepository.findById(id).get());
        }
        rolerouteRepository.save(roleroute);
        return true;
    }

}

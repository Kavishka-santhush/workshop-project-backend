package com.omis.userManagementService.service.impl;

import com.omis.userManagementService.models.Category;
import com.omis.userManagementService.models.Route;
import com.omis.userManagementService.payload.response.RouteAllResponseDTO;
import com.omis.userManagementService.payload.response.RouteRequest;
import com.omis.userManagementService.payload.response.RouteResponse;
import com.omis.userManagementService.repository.RouteRepository;
import com.omis.userManagementService.service.CategoryService;
import com.omis.userManagementService.service.RouteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class RouteServiceImpl implements RouteService {



    @Autowired
    RouteRepository routeRepository;

    @Autowired
    CategoryService categoryService;

    @Override
    public List<RouteAllResponseDTO> getAllRoutes() {
        Sort sort = Sort.by(Sort.Order.asc("categoryId"));
        List<Route> all = routeRepository.findAll(sort);
        List<RouteAllResponseDTO> responseList = new ArrayList<>();
        for (Route route:all){
            RouteAllResponseDTO routeResponse = new RouteAllResponseDTO();
            routeResponse.setId(route.getId());
            routeResponse.setCategoryId(route.getCategoryId().getId());
            routeResponse.setCategoryName(route.getCategoryId().getCategoryName());
            if (route.getParentId()!=null){
                Optional<Route> route1 = routeRepository.findById(route.getParentId());
                if(route1.isPresent()){
                    routeResponse.setLabel(route1.get().getLabel());
                    routeResponse.setParentId(route1.get().getParentId());

                }
            }

            routeResponse.setLabelName(route.getLabel());
            routeResponse.setActive(route.getActive());
            routeResponse.setIsParent(route.getIsParent());
            routeResponse.setRouteLink(route.getRouteLink());
            responseList.add(routeResponse);
        }
        return  responseList;
    }


    @Override
    public List<RouteResponse> getAllActiveRoutes(){
        Sort sort = Sort.by(Sort.Order.asc("categoryId"));
        List<Route> all = routeRepository.findAllByActiveAndIsParent(true,false,sort);
        List<RouteResponse> responseList = new ArrayList<>();
        for (Route route:all){
            RouteResponse routeResponse = new RouteResponse();
            routeResponse.setId(route.getId());
            routeResponse.setCategoryName(route.getCategoryId().getCategoryName());
            routeResponse.setCategoryId(route.getCategoryId().getId());
            routeResponse.setLabel(route.getLabel());
            responseList.add(routeResponse);
        }
        return  responseList;
    }

//    @Override
//    public List<RouteResponse> getAllRouteResponse() {
//        List<Route> routes = routeRepository.findAll();
//        List<RouteResponse> routeResponseList = new ArrayList<>();
//        for (int i = 0; i < routes.size(); i++) {
//            routeResponseList.add(new RouteResponse());
//        }
//        return routeResponseList;
//    }

    @Override
    public String addNewRoute(RouteRequest routeRequest) {
        try {
            Route route = new Route();
            if (createRoute(routeRequest, route))
                return "error : No value present for category ID : " + routeRequest.getCategoryId().toString();
            route = routeRepository.save(route);
            return "success : New Route with ID (" + route.getId().toString() + ") created successfully";
        }catch (Error e){
            return "error : " + e.getLocalizedMessage();
        }

    }

    @Override
    public String updateRoute(RouteRequest routeRequest) {
        try{
            Optional<Route> routeOptional = routeRepository.findById(routeRequest.getId());
            if (routeOptional.isPresent()){
                Route route = routeOptional.get();
                if (createRoute(routeRequest, route))
                    return "error : No value present for category ID : " + routeRequest.getCategoryId().toString();
                routeRepository.save(route);
                return "success : Route with ID (" + route.getId().toString() + ") updated successfully";
            }

        }catch (Error e){
            return "error : " + e.getLocalizedMessage();
        }
        return null;
    }

    private boolean createRoute(RouteRequest routeRequest, Route route) {
        route.setRouteLink(routeRequest.getRouteLink());
        Category category = categoryService.findById(routeRequest.getCategoryId());
        if(category==null){
            return true;
        }
        route.setIsParent(routeRequest.getIsParent());
        route.setLabel(routeRequest.getLabelName());
        route.setParentId(routeRequest.getParentId());
        route.setCategoryId(category);
        route.setActive(routeRequest.getActive());
        return false;
    }

    @Override
    public String archiveRoute(Long id) {
        try{
            Route route = routeRepository.findById(id).orElseThrow();
            //Set archive false
            //route.setActive(false);
            routeRepository.delete(route);
            return "success : ";
        }catch (Error e){
            return "error : " + e.getLocalizedMessage();
        }
    }
}

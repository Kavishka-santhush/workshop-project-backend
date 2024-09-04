package com.omis.userManagementService.service;

import com.omis.userManagementService.payload.response.RouteAllResponseDTO;
import com.omis.userManagementService.payload.response.RouteRequest;
import com.omis.userManagementService.payload.response.RouteResponse;

import java.util.List;

public interface RouteService {
    List<RouteAllResponseDTO> getAllRoutes();

    List<RouteResponse> getAllActiveRoutes();

    String addNewRoute(RouteRequest routeRequest);
    String updateRoute(RouteRequest route);
    String archiveRoute(Long id);
}

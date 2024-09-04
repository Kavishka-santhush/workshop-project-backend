package com.omis.userManagementService.controller;

import com.omis.userManagementService.models.Route;
import com.omis.userManagementService.payload.response.RouteRequest;
import com.omis.userManagementService.payload.response.RouteResponse;
import com.omis.userManagementService.service.RouteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/user_management/routes")
public class RouteController {

    @Autowired
    RouteService routeService;

    @GetMapping(value ="/get_all_routes")
    public ResponseEntity<?> getAllRoutes(){
        return ResponseEntity.ok().body(routeService.getAllRoutes());
    }

    @GetMapping("/get_all_active_routes")
    public ResponseEntity<List<RouteResponse>> getAllActiveRoutes(){
        List<RouteResponse> response = routeService.getAllActiveRoutes();
        if(!response.isEmpty()){
            return ResponseEntity.ok().body(response);
        }else{
            return ResponseEntity.badRequest().body(response);
        }
    }

    @PostMapping("/add_new_route")
    public ResponseEntity<?> addNewRoute(@RequestBody RouteRequest routeRequest){
        String response = routeService.addNewRoute(routeRequest);
        if(response.toLowerCase().startsWith("success")){
            return ResponseEntity.ok().body(response);
        }else{
            return ResponseEntity.badRequest().body(response);
        }
    }

    @PutMapping("/update_route")
    public ResponseEntity<?> updateRoute(@RequestBody RouteRequest routeRequest){
        System.out.println("function start");
        String response = routeService.updateRoute(routeRequest);

        if(response.toLowerCase().startsWith("success")){
            return ResponseEntity.ok().body(response);
        }else{
            return ResponseEntity.badRequest().body(response);
        }
    }

    @DeleteMapping("/archive_route")
    public ResponseEntity<?> archiveRoute(@RequestParam("id") Long id){
        String response = routeService.archiveRoute(id);
        System.out.println("response : "+ response);
        if(response.toLowerCase().startsWith("success")){
            return ResponseEntity.ok().body(response);
        }else{
            return ResponseEntity.badRequest().body(response);
        }
    }



}

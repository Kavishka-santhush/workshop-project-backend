package com.omis.workshopManagementSystemOUSL.controller;

import com.omis.workshopManagementSystemOUSL.models.job.Job;
import com.omis.workshopManagementSystemOUSL.models.user.User;
import com.omis.workshopManagementSystemOUSL.payload.request.technician_request.TechnicianDTO;
import com.omis.workshopManagementSystemOUSL.service.user.TechnicianService;
import com.omis.workshopManagementSystemOUSL.wrappers.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/technicians")
public class TechnicianController {

    @Autowired
    private TechnicianService technicianService;

    @GetMapping("/{name}")
    public ResponseEntity<ApiResponse<List<TechnicianDTO>>> getTechnicians(@PathVariable String name) {
        List<TechnicianDTO> technicians = technicianService.searchTechniciansByName(name);
        ApiResponse<List<TechnicianDTO>> response = new ApiResponse<>(HttpStatus.OK.value(), "technicians fetched successfully", technicians);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping()
    public List<TechnicianDTO> getAllTechnicians() {
        return technicianService.getAllTechnicians();
    }

    @GetMapping("/test")
    public String test() {
        return "succsess";
    }

}

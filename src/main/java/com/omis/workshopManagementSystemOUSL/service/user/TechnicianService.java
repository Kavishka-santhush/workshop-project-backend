package com.omis.workshopManagementSystemOUSL.service.user;

import com.omis.workshopManagementSystemOUSL.models.user.User;
import com.omis.workshopManagementSystemOUSL.payload.request.technician_request.TechnicianDTO;

import java.util.List;

public interface TechnicianService {
    List<TechnicianDTO> searchTechniciansByName(String name);
    List<TechnicianDTO> getAllTechnicians();
}

package com.omis.workshopManagementSystemOUSL.mapper;

import com.omis.workshopManagementSystemOUSL.models.user.User;
import com.omis.workshopManagementSystemOUSL.payload.request.technician_request.TechnicianDTO;
import org.springframework.stereotype.Service;

@Service
public class TechnicianMapper {

    public TechnicianDTO toTechnicianResponseDTO(User user) {
        TechnicianDTO technicianDTO = new TechnicianDTO();

        technicianDTO.setId(technicianDTO.getId());
        technicianDTO.setUserName(user.getUserName());
        technicianDTO.setEmail(user.getEmail());
        technicianDTO.setRoleId(user.getRoles().iterator().next().getId());

        return technicianDTO;
    }


}

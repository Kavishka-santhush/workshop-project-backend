package com.omis.workshopManagementSystemOUSL.service.user.Impl;

import com.omis.workshopManagementSystemOUSL.mapper.TechnicianMapper;
import com.omis.workshopManagementSystemOUSL.models.user.User;
import com.omis.workshopManagementSystemOUSL.payload.request.technician_request.TechnicianDTO;
import com.omis.workshopManagementSystemOUSL.repository.user.UserRepository;
import com.omis.workshopManagementSystemOUSL.service.user.TechnicianService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;


@Service
public class TechnicianServiceImpl implements TechnicianService {


    @Autowired
    private UserRepository userRepository;


    private final TechnicianMapper technicianMapper;

    public TechnicianServiceImpl(TechnicianMapper technicianMapper) {
        this.technicianMapper = technicianMapper;
    }


//    @Override
//    public List<TechnicianDTO> searchTechniciansByName(String name) {
//        return new ArrayList<>()List<TechnicianDTO>
//    }

    @Override
    public List<TechnicianDTO> searchTechniciansByName(String name) {
        return userRepository.findUsersByRoleAndUsername(name)
                .stream()
                .map(technicianMapper::toTechnicianResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<TechnicianDTO> getAllTechnicians() {
        return userRepository.findByRoles_Id(2).
                stream().
                map(technicianMapper::toTechnicianResponseDTO).
                collect(Collectors.toList());
    }
}

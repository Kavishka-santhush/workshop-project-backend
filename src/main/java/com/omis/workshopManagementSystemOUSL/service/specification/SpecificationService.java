package com.omis.workshopManagementSystemOUSL.service.specification;


import com.omis.workshopManagementSystemOUSL.payload.request.specification_request.SpecificationRequestDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.specification_response.SpecificationResponseDTO;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface SpecificationService {


    ResponseEntity<SpecificationResponseDTO> getSpecificationById(Long id);

    public ResponseEntity<SpecificationResponseDTO> saveSpecification(SpecificationRequestDTO specificationRequestDTO);

    ResponseEntity<SpecificationResponseDTO> updateSpecification(Long id, SpecificationRequestDTO specificationRequestDTO);

    boolean deleteSpecification(Long id);


    public ResponseEntity<List<SpecificationResponseDTO>> getAllSpecification();
}

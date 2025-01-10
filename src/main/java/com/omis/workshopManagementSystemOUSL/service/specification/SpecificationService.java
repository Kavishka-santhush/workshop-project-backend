package com.omis.workshopManagementSystemOUSL.service.specification;


import com.omis.workshopManagementSystemOUSL.payload.request.specification_request.SpecificationRequestDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.specification_response.SpecificationResponseDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.supplier_response.SupplierResponseDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface SpecificationService {


    SpecificationResponseDTO getSpecificationById(Long id);

    SpecificationResponseDTO saveSpecification(SpecificationRequestDTO specificationRequestDTO);

    SpecificationResponseDTO updateSpecification(SpecificationRequestDTO specificationRequestDTO);

    void deleteSpecification(Long id);

    public Page<SpecificationResponseDTO> getAllSpecification(Pageable pageable, String user_input, List<Long> itemTypeIds, List<Long> itemSubTypeIds, List<Boolean> isSerialNumberImportant);

    List<SpecificationResponseDTO> findSpecification(String userInput, Long itemSubTypeId);
}

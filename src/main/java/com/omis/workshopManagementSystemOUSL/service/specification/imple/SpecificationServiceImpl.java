package com.omis.workshopManagementSystemOUSL.service.specification.imple;

import com.omis.workshopManagementSystemOUSL.models.specification.Specification;

import com.omis.workshopManagementSystemOUSL.models.type.ItemSubType;
import com.omis.workshopManagementSystemOUSL.payload.request.specification_request.SpecificationRequestDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.specification_response.SpecificationResponseDTO;
import com.omis.workshopManagementSystemOUSL.repository.specification.SpecificationRepository;
import com.omis.workshopManagementSystemOUSL.repository.type.ItemSubTypeRepository;
import com.omis.workshopManagementSystemOUSL.service.specification.SpecificationService;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;


@Service
@Transactional
public class SpecificationServiceImpl implements SpecificationService {


    @Autowired
    ItemSubTypeRepository itemSubTypeRepository;
    @Autowired
    SpecificationRepository specificationRepository;
    @Autowired
    ModelMapper modelMapper;

    @Override
    public ResponseEntity<SpecificationResponseDTO> getSpecificationById(Long id) {

        Optional<Specification> specObj = specificationRepository.findById(id);
        SpecificationResponseDTO specificationResponseDTO = null;

        if (specObj.isPresent()) {
            specificationResponseDTO = convertSpecificationToSpecificationResponseDTO(specObj.get());
            return new ResponseEntity<>(specificationResponseDTO, HttpStatus.OK);

        } else {
            return new ResponseEntity<>(specificationResponseDTO, HttpStatus.NO_CONTENT);
        }

    }

    @Override

    public ResponseEntity<SpecificationResponseDTO> saveSpecification(SpecificationRequestDTO specificationRequestDTO) {

        Specification specification = convertSpecificationRequestDTOToSpecification(specificationRequestDTO);
        Specification specificationObj = specificationRepository.save(specification);
        SpecificationResponseDTO responseDTO = new SpecificationResponseDTO(specificationObj.getId(), specificationObj.getItemname(), specificationObj.getSpecification(), specificationObj.isIsserialnumberavailable(), specificationObj.getItemSubType().getId());
        return ResponseEntity.ok(responseDTO);

    }


    @Override
    public ResponseEntity<SpecificationResponseDTO> updateSpecification(Long id, SpecificationRequestDTO specificationRequestDTO) {

        Specification specification = specificationRepository.findById(id).orElseThrow(() -> new RuntimeException("Specification not found"));
        modelMapper.map(specificationRequestDTO, specification);
        specification = specificationRepository.save(specification);
        return ResponseEntity.ok(modelMapper.map(specification, SpecificationResponseDTO.class));

    }


    @Override
    public boolean deleteSpecification(Long id) {

        if (specificationRepository.existsById(id)) {
            specificationRepository.deleteById(id);
            return true;
        }
        return false;
    }


    public ResponseEntity<List<SpecificationResponseDTO>> getAllSpecification() {

        List<Specification> specifications = specificationRepository.findAll();
        List<SpecificationResponseDTO> specificationDTOs = specifications.stream().map(this::convertSpecificationToSpecificationResponseDTO).collect(Collectors.toList());

        // Return the mapped DTOs
        return new ResponseEntity<>(specificationDTOs, HttpStatus.OK);

    }


    private SpecificationResponseDTO convertSpecificationToSpecificationResponseDTO(Specification specification) {
        SpecificationResponseDTO specificationResponseDTO = new SpecificationResponseDTO();
        specificationResponseDTO.setId(specification.getId());
        specificationResponseDTO.setItemname(specification.getItemname());
        specificationResponseDTO.setSpecification(specification.getSpecification());
        specificationResponseDTO.setIsserialnumberavailable(specification.isIsserialnumberavailable());
        specificationResponseDTO.setItemsubtypeid(specification.getItemSubType().getId());

        return specificationResponseDTO;
    }


    private Specification convertSpecificationRequestDTOToSpecification(SpecificationRequestDTO specificationRequestDTO) {

        Long itemSubTypeId = specificationRequestDTO.getItemsubtypeid();
        ItemSubType itemSubType = itemSubTypeRepository.getReferenceById(itemSubTypeId);

        Specification specification = new Specification();
        specification.setId(specificationRequestDTO.getId());
        specification.setItemname(specificationRequestDTO.getItemname());
        specification.setSpecification(specificationRequestDTO.getSpecification());
        specification.setIsserialnumberavailable(specificationRequestDTO.isIsserialnumberavailable());
        specification.setItemSubType(itemSubType);

        return specification;
    }
}


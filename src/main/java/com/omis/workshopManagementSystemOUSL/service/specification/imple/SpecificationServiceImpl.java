package com.omis.workshopManagementSystemOUSL.service.specification.imple;

import com.omis.workshopManagementSystemOUSL.models.specification.Specification;

import com.omis.workshopManagementSystemOUSL.models.type.ItemSubType;
import com.omis.workshopManagementSystemOUSL.models.type.SpecComponentType;
import com.omis.workshopManagementSystemOUSL.models.type.SubCategoryType;
import com.omis.workshopManagementSystemOUSL.payload.request.specification_request.SpecificationRequestDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.specification_response.SpecificationEntryDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.specification_response.SpecificationResponseDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.type_response.TypeResponseDTO;
import com.omis.workshopManagementSystemOUSL.repository.specification.SpecificationRepository;
import com.omis.workshopManagementSystemOUSL.repository.type.ItemSubTypeRepository;
import com.omis.workshopManagementSystemOUSL.repository.type.SpecComponentTypeRepository;
import com.omis.workshopManagementSystemOUSL.repository.type.SubCategoryTypeRepository;
import com.omis.workshopManagementSystemOUSL.service.specification.SpecificationService;
import com.omis.workshopManagementSystemOUSL.utils.converters.ListSpecificationJsonConverter.SpecificationEntry;
import com.omis.workshopManagementSystemOUSL.utils.exeption_handler.exceptions.ResourceNotFoundException;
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
    SpecComponentTypeRepository specComponentTypeRepository;
    @Autowired
    SubCategoryTypeRepository subCategoryTypeRepository;
    @Autowired
    ModelMapper modelMapper;

    @Override
    public SpecificationResponseDTO getSpecificationById(Long id) {

        Optional<Specification> specObj = Optional.ofNullable(specificationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Specification not found")));

        SpecificationResponseDTO specificationResponseDTO = convertSpecificationToSpecificationResponseDTO(specObj.get());
        return specificationResponseDTO;
    }

    @Override
    public SpecificationResponseDTO saveSpecification(SpecificationRequestDTO specificationRequestDTO) {

        Specification specification = convertSpecificationRequestDTOToSpecification(specificationRequestDTO);
        Specification specificationObj = specificationRepository.save(specification);
//        SpecificationResponseDTO responseDTO = new SpecificationResponseDTO(specificationObj.getId(), specificationObj.getItemName(), specificationObj.getSpecification(), specificationObj.isSerialNumberAvailable(), specificationObj.getItemSubType().getId());
        return null;

    }


    @Override
    public SpecificationResponseDTO updateSpecification(Long id, SpecificationRequestDTO specificationRequestDTO) {

        Specification specification = specificationRepository.findById(id).orElseThrow(() -> new RuntimeException("Specification not found"));
        modelMapper.map(specificationRequestDTO, specification);
        specification = specificationRepository.save(specification);
        return modelMapper.map(specification, SpecificationResponseDTO.class);

    }


    @Override
    public boolean deleteSpecification(Long id) {

        if (specificationRepository.existsById(id)) {
            specificationRepository.deleteById(id);
            return true;
        }
        return false;
    }


    public List<SpecificationResponseDTO> getAllSpecification() {

        List<Specification> specifications = specificationRepository.findAll();
        List<SpecificationResponseDTO> specificationDTOs = specifications.stream().map(this::convertSpecificationToSpecificationResponseDTO).collect(Collectors.toList());

        // Return the mapped DTOs
        return specificationDTOs;
    }


    private SpecificationResponseDTO convertSpecificationToSpecificationResponseDTO(Specification specification) {
        SpecificationResponseDTO dto = new SpecificationResponseDTO();

        dto.setId(specification.getId());
        dto.setItemName(specification.getItemName());
        dto.setSerialNumberAvailable(specification.isSerialNumberAvailable());

        // Process the specification list
        List<SpecificationEntryDTO> specificationEntries = specification.getSpecification().stream()
                .map(entry -> {
                    // Fetch SpecComponentType and SubCategoryType based on the key and value
                    SpecComponentType specComponentType = specComponentTypeRepository.findById(entry.getKey())
                            .orElseThrow(() -> new RuntimeException("SpecComponentType not found for key: " + entry.getKey()));

                    SubCategoryType subCategoryType = subCategoryTypeRepository.findById(entry.getValue())
                            .orElseThrow(() -> new RuntimeException("SubCategoryType not found for value: " + entry.getValue()));

                    // Map to DTO
                    SpecificationEntryDTO entryDTO = new SpecificationEntryDTO();
                    entryDTO.setSpecComponentType(new TypeResponseDTO(specComponentType.getId(), specComponentType.getTypeName()));
                    entryDTO.setSubCategoryType(new TypeResponseDTO(subCategoryType.getId(), subCategoryType.getTypeName()));

                    return entryDTO;
                })
                .collect(Collectors.toList());
        dto.setSpecification(specificationEntries);
        return dto;
    }



    private Specification convertSpecificationRequestDTOToSpecification(SpecificationRequestDTO specificationRequestDTO) {

        Long itemSubTypeId = specificationRequestDTO.getItemSubTypeId();
        ItemSubType itemSubType = itemSubTypeRepository.getReferenceById(itemSubTypeId);

        Specification specification = new Specification();
        specification.setItemName(specificationRequestDTO.getItemName());
        specification.setSpecification(specificationRequestDTO.getSpecification());
        specification.setSerialNumberAvailable(specificationRequestDTO.isSerialNumberAvailable());
        specification.setItemSubType(itemSubType);

        return specification;
    }
}


package com.omis.workshopManagementSystemOUSL.service.specification.imple;

import com.omis.workshopManagementSystemOUSL.models.invoice.Invoice;
import com.omis.workshopManagementSystemOUSL.models.job.Job;
import com.omis.workshopManagementSystemOUSL.models.specification.Specification;

import com.omis.workshopManagementSystemOUSL.models.supplier.Supplier;
import com.omis.workshopManagementSystemOUSL.models.type.ItemSubType;
import com.omis.workshopManagementSystemOUSL.models.type.ItemType;
import com.omis.workshopManagementSystemOUSL.models.type.SpecComponentType;
import com.omis.workshopManagementSystemOUSL.models.type.SubCategoryType;
import com.omis.workshopManagementSystemOUSL.payload.request.specification_request.SpecificationRequestDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.invoice.InvoiceResponseDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.specification_response.SpecificationEntryDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.specification_response.SpecificationResponseDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.supplier_response.SupplierResponseDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.type_response.SubTypeResponseDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.type_response.TypeResponseDTO;
import com.omis.workshopManagementSystemOUSL.repository.specification.SpecificationFilter;
import com.omis.workshopManagementSystemOUSL.repository.specification.SpecificationRepository;
import com.omis.workshopManagementSystemOUSL.repository.type.ItemSubTypeRepository;
import com.omis.workshopManagementSystemOUSL.repository.type.ItemTypeRepository;
import com.omis.workshopManagementSystemOUSL.repository.type.SpecComponentTypeRepository;
import com.omis.workshopManagementSystemOUSL.repository.type.SubCategoryTypeRepository;
import com.omis.workshopManagementSystemOUSL.service.specification.SpecificationService;
import com.omis.workshopManagementSystemOUSL.utils.converters.ListSpecificationJsonConverter.SpecificationEntry;
import com.omis.workshopManagementSystemOUSL.utils.exeption_handler.exceptions.ResourceNotFoundException;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;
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
    @Autowired
    private ItemTypeRepository itemTypeRepository;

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
        SpecificationResponseDTO responseDTO = convertSpecificationToSpecificationResponseDTO(specificationObj);
        return responseDTO;

    }


    @Override
    public SpecificationResponseDTO updateSpecification(SpecificationRequestDTO specificationRequestDTO) {

        Specification specification = specificationRepository.findById(specificationRequestDTO.getId()).orElseThrow(() -> new ResourceNotFoundException("Specification not found"));
        specification = convertSpecificationRequestDTOToSpecification(specificationRequestDTO);
        specification = specificationRepository.save(specification);
        SpecificationResponseDTO responseDTO = convertSpecificationToSpecificationResponseDTO(specification);
        return responseDTO;

    }


    @Override
    public void deleteSpecification(Long id) {
        Specification specification = specificationRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Specification not found"));
        specification.setIsDeleted(true);
    }


//    @Override
//    public Page<SpecificationResponseDTO> getAllSpecification(Pageable pageable) {
//        // Fetch paginated data directly
//        Page<Specification> specificationsPage = specificationRepository.findAllByIsDeletedFalse(pageable);
//
//        // Convert entities to DTOs
//        List<SpecificationResponseDTO> specificationDTOs = specificationsPage.getContent()
//                .stream()
//                .map(this::convertSpecificationToSpecificationResponseDTO)
//                .collect(Collectors.toList());
//
//        // Wrap DTOs in a PageImpl with the same metadata as the original Page
//        return new PageImpl<>(specificationDTOs, pageable, specificationsPage.getTotalElements());
//    }

    @Override
    public Page<SpecificationResponseDTO> getAllSpecification(
            Pageable pageable,
            List<Long> itemTypeIds
//            Boolean isSerialNumberImportant
    ) {
        List<Boolean> isSerialNumberImportant = new ArrayList<>();
        // Create the Specification based on the filters
        Specification spec = (Specification) SpecificationFilter.withFilters(itemTypeIds, isSerialNumberImportant);

        // Fetch paginated data using the Specification
        Page<Specification> specificationsPage = specificationRepository.findAllBySpecification(spec, pageable);

        // Convert entities to DTOs
        List<SpecificationResponseDTO> specificationDTOs = specificationsPage.getContent()
                .stream()
                .map(this::convertSpecificationToSpecificationResponseDTO)
                .collect(Collectors.toList());

        // Return the wrapped DTOs in a PageImpl
        return new PageImpl<>(specificationDTOs, pageable, specificationsPage.getTotalElements());
    }



    @Override
    public Page<SpecificationResponseDTO> findSpecification(String userInput, Pageable pageable) {
        // Fetch data from repository
        Page<Specification> specificationsPage = specificationRepository
                .findByItemNameIgnoreCaseContainingAndIsDeletedFalse(
                        userInput,
                        pageable
                );

        // Convert entities to DTOs
        List<SpecificationResponseDTO> specificationDTOs = specificationsPage.getContent()
                .stream()
                .map(this::convertSpecificationToSpecificationResponseDTO)
                .collect(Collectors.toList());

        // Wrap DTOs in a PageImpl with the same metadata as the original Page
        return new PageImpl<>(specificationDTOs, pageable, specificationsPage.getTotalElements());
    }


    @Override
    public List<SpecificationResponseDTO> findSpecification(String userInput, Long itemSubTypeId) {
        // Define pagination: page 0 with max 5 results
        Pageable pageable = PageRequest.of(0, 5);

        // Fetch specifications matching the user input with pagination
        List<Specification> specifications = specificationRepository.findByItemNameIgnoreCaseContainingAndIsDeletedFalseAndItemSubTypeId(userInput, itemSubTypeId, pageable);

        // Map the Specification entities to SpecificationResponseDTOs
        return specifications.stream()
                .map(this::convertSpecificationToSpecificationResponseDTO)
                .collect(Collectors.toList());
    }


    private SpecificationResponseDTO convertSpecificationToSpecificationResponseDTO(Specification specification) {
        SpecificationResponseDTO dto = new SpecificationResponseDTO();

        dto.setId(specification.getId());
        dto.setItemName(specification.getItemName());
        dto.setSerialNumberAvailable(specification.isSerialNumberAvailable());
        dto.setItemSubType(new SubTypeResponseDTO(specification.getItemSubType().getId(), specification.getItemSubType().getTypeName(), specification.getItemSubType().getNamingLogic()));
        dto.setItemType(new TypeResponseDTO(specification.getItemSubType().getItemType().getId(), specification.getItemSubType().getItemType().getTypeName()));

        // Process the specification list
        List<SpecificationEntryDTO> specificationEntries = specification.getSpecification().stream()
                .map(entry -> {
                    // Fetch SpecComponentType and SubCategoryType based on the key and value
                    SpecComponentType specComponentType = specComponentTypeRepository.findById(entry.getKey())
                            .orElseThrow(() -> new RuntimeException("SpecComponentType not found for key: " + entry.getKey()));

                    // Map to DTO
                    SpecificationEntryDTO entryDTO = new SpecificationEntryDTO();

                    if (entry.getValue() != null) {
                        SubCategoryType subCategoryType = subCategoryTypeRepository.findById(entry.getValue())
                            .orElseThrow(() -> new RuntimeException("SubCategoryType not found for value: " + entry.getValue()));
                        entryDTO.setSubCategoryType(new TypeResponseDTO(subCategoryType.getId(), subCategoryType.getTypeName()));
                    } else {
                        entryDTO.setSubCategoryType(new TypeResponseDTO(null, null));
                    }

                    entryDTO.setSpecComponentType(new TypeResponseDTO(specComponentType.getId(), specComponentType.getTypeName()));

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
        if (specificationRequestDTO.getId() != null) {
            specification.setId(specificationRequestDTO.getId());
        }
        specification.setItemName(specificationRequestDTO.getItemName());
        specification.setSpecification(specificationRequestDTO.getSpecification());
        specification.setSerialNumberAvailable(Boolean.parseBoolean(specificationRequestDTO.getIsSerialNumberAvailable()));
        specification.setItemSubType(itemSubType);

        return specification;
    }
}


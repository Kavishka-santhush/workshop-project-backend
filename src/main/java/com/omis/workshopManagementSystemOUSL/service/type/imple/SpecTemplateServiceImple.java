package com.omis.workshopManagementSystemOUSL.service.type.imple;

import com.omis.workshopManagementSystemOUSL.models.type.ItemSubType;
import com.omis.workshopManagementSystemOUSL.models.type.SpecComponentType;
import com.omis.workshopManagementSystemOUSL.payload.request.type_request.SpecTemplateRequestDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.type_response.SpecTemplateResponseDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.type_response.TypeResponseDTO;
import com.omis.workshopManagementSystemOUSL.repository.type.ItemSubTypeRepository;
import com.omis.workshopManagementSystemOUSL.repository.type.SpecComponentTypeRepository;
import com.omis.workshopManagementSystemOUSL.service.type.SpecTemplateService;
import com.omis.workshopManagementSystemOUSL.utils.exeption_handler.exceptions.CustomException;
import com.omis.workshopManagementSystemOUSL.utils.exeption_handler.exceptions.ResourceNotFoundException;
import org.modelmapper.ModelMapper;
import jakarta.transaction.Transactional;
import org.modelmapper.internal.bytebuddy.implementation.bytecode.Throw;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

@Service
@Transactional
public class SpecTemplateServiceImple implements SpecTemplateService {

    @Autowired
    ItemSubTypeRepository itemSubTypeRepository;
    @Autowired
    SpecComponentTypeRepository specComponentTypeRepository;

    @Autowired
    SpecTemplateService specTemplateService;


    @Override
    public void addSpecComponentTypesToItemSubType(Long itemSubTypeId, List<Long> specComponentTypeIds) {
        // Find the ItemSubType by ID
        ItemSubType itemSubType = itemSubTypeRepository.findById(itemSubTypeId)
                .orElseThrow(() -> new ResourceNotFoundException("ItemSubType not found"));

        // Initialize the collection if it's null (important for lazy loading)
        if (itemSubType.getSpecComponentTypes() == null) {
            itemSubType.setSpecComponentTypes(new ArrayList<>());
        }

        // Find the SpecComponentTypes by their IDs
        List<SpecComponentType> specComponentTypes = specComponentTypeRepository.findAllById(specComponentTypeIds);
        // Associate SpecComponentTypes with the ItemSubType
        itemSubType.getSpecComponentTypes().addAll(specComponentTypes);

        // Save the updated ItemSubType
        itemSubTypeRepository.save(itemSubType);
    }

    @Override
    public SpecTemplateResponseDTO getSpecTemplateForItemSubType(Long itemSubTypeId) {

        ItemSubType itemSubType = itemSubTypeRepository.getReferenceById(itemSubTypeId);

        List<Integer> naming_order = new ArrayList<>();
        List<Long> spec_components = new ArrayList<>();
        naming_order = itemSubType.getNamingLogic();

        spec_components = specComponentTypeRepository.findSpecComponentTypeIdsByItemSubTypeId(itemSubTypeId);

        SpecTemplateResponseDTO specTemplateResponseDTO = new SpecTemplateResponseDTO();
        specTemplateResponseDTO.setItem_sub_type_id(itemSubTypeId);
        specTemplateResponseDTO.setSpec_components(spec_components);
        specTemplateResponseDTO.setNaming_order(naming_order);

        return specTemplateResponseDTO;

    }

    @Override
    public SpecTemplateResponseDTO setSpecTemplateForItemSubType(SpecTemplateRequestDTO specTemplateRequestDTO) {


        ItemSubType itemSubType = itemSubTypeRepository.getReferenceById(specTemplateRequestDTO.getItem_sub_type_id());

//        itemSubType.setNamingLogic(specTemplateRequestDTO.getNaming_order());
//        itemSubTypeRepository.save(itemSubType);

        List<Long> spec_components = specTemplateRequestDTO.getSpec_components();

        specTemplateService.addSpecComponentTypesToItemSubType(itemSubType.getId(), spec_components);

        // Map ItemSubType and specComponents to SpecTemplateResponseDTO
        return new SpecTemplateResponseDTO(specTemplateRequestDTO.getItem_sub_type_id(), specTemplateRequestDTO.getNaming_order(), specTemplateRequestDTO.getSpec_components());



    }


    @Override
    public void removeSpecComponentTypesFromItemSubType(Long itemSubTypeId, List<Long> specComponentTypeIds) {
        // Find the ItemSubType by ID
        ItemSubType itemSubType = itemSubTypeRepository.findById(itemSubTypeId)
                .orElseThrow(() -> new ResourceNotFoundException("ItemSubType not found"));

        // Find the SpecComponentTypes by their IDs
        List<SpecComponentType> specComponentTypes = specComponentTypeRepository.findAllById(specComponentTypeIds);

        for (SpecComponentType specComponentType : specComponentTypes) {
            if (!itemSubType.getSpecComponentTypes().contains(specComponentType)) {
                throw new CustomException("Some components are not in " + itemSubType.getTypeName(), HttpStatus.NOT_FOUND);
            }
        }

        // Remove the associations between the ItemSubType and the SpecComponentTypes
        specComponentTypes.forEach(itemSubType.getSpecComponentTypes()::remove);

        // Save the updated ItemSubType
        itemSubTypeRepository.save(itemSubType);
    }

    @Override
    public List<TypeResponseDTO> getSpecComponentTypesForItemSubType(Long itemSubTypeId) {
        // Find the ItemSubType by ID
        ItemSubType itemSubType = itemSubTypeRepository.findById(itemSubTypeId)
                .orElseThrow(() -> new ResourceNotFoundException("ItemSubType not found"));

        // Map the SpecComponentTypes to DTOs
        List<TypeResponseDTO> specComponentTypeDTOs = new ArrayList<>();
        for (SpecComponentType specComponentType : itemSubType.getSpecComponentTypes()) {
            TypeResponseDTO dto = new TypeResponseDTO(
                    specComponentType.getId(),
                    specComponentType.getTypeName()
            );
            specComponentTypeDTOs.add(dto);
        }

        return specComponentTypeDTOs;
    }



    @Override
    public void removeAllSpecComponentTypesFromItemSubType(Long itemSubTypeId) {
        // Find the ItemSubType by ID
        ItemSubType itemSubType = itemSubTypeRepository.findById(itemSubTypeId)
                .orElseThrow(() -> new ResourceNotFoundException("ItemSubType not found"));

        if (itemSubType.getSpecComponentTypes().isEmpty()) {
            throw new CustomException("Components don't exists in " + itemSubType.getTypeName(), HttpStatus.NOT_FOUND);
        }

        // Clear all associated SpecComponentTypes
        itemSubType.getSpecComponentTypes().clear();

        // Save the updated ItemSubType
        itemSubTypeRepository.save(itemSubType);
    }

    @Override
    public List<TypeResponseDTO> getAllCategories() {
        return List.of();
    }

    @Override
    public TypeResponseDTO editCategory(Long id, String newCategoryName) {
        return null;
    }

    @Override
    public TypeResponseDTO deleteCategory(Long itemId) {
        return null;
    }
}

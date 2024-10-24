package com.omis.workshopManagementSystemOUSL.service.type.imple;

import com.omis.workshopManagementSystemOUSL.models.type.TypeSubType;
import com.omis.workshopManagementSystemOUSL.models.type.SpecComponentType;
import com.omis.workshopManagementSystemOUSL.payload.response.type_response.TypeResponseDTO;
import com.omis.workshopManagementSystemOUSL.repository.type.TypeSubTypeRepository;
import com.omis.workshopManagementSystemOUSL.repository.type.SpecComponentTypeRepository;
import com.omis.workshopManagementSystemOUSL.service.type.SpecTemplateService;
import com.omis.workshopManagementSystemOUSL.utils.exeption_handler.exceptions.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

@Service
public class SpecTemplateServiceImple implements SpecTemplateService {

    @Autowired
    TypeSubTypeRepository itemSubTypeRepository;
    @Autowired
    SpecComponentTypeRepository specComponentTypeRepository;

    @Override
    public void addSpecComponentTypesToItemSubType(Long itemSubTypeId, List<Long> specComponentTypeIds) {
        // Find the TypeSubType by ID
        TypeSubType itemSubType = itemSubTypeRepository.findById(itemSubTypeId)
                .orElseThrow(() -> new ResourceNotFoundException("TypeSubType not found"));

        // Initialize the collection if it's null (important for lazy loading)
        if (itemSubType.getSpecComponentTypes() == null) {
            itemSubType.setSpecComponentTypes(new HashSet<>());
        }

        // Find the SpecComponentTypes by their IDs
        List<SpecComponentType> specComponentTypes = specComponentTypeRepository.findAllById(specComponentTypeIds);

        // Associate SpecComponentTypes with the TypeSubType
        itemSubType.getSpecComponentTypes().addAll(specComponentTypes);

        // Save the updated TypeSubType
        itemSubTypeRepository.save(itemSubType);
    }


    @Override
    public void removeSpecComponentTypesFromItemSubType(Long itemSubTypeId, List<Long> specComponentTypeIds) {
        // Find the TypeSubType by ID
        TypeSubType itemSubType = itemSubTypeRepository.findById(itemSubTypeId)
                .orElseThrow(() -> new ResourceNotFoundException("TypeSubType not found"));

        // Find the SpecComponentTypes by their IDs
        List<SpecComponentType> specComponentTypes = specComponentTypeRepository.findAllById(specComponentTypeIds);

        // Remove the associations between the TypeSubType and the SpecComponentTypes
        specComponentTypes.forEach(itemSubType.getSpecComponentTypes()::remove);

        // Save the updated TypeSubType
        itemSubTypeRepository.save(itemSubType);
    }

    @Override
    public List<TypeResponseDTO> getSpecComponentTypesForItemSubType(Long itemSubTypeId) {
        // Find the TypeSubType by ID
        TypeSubType itemSubType = itemSubTypeRepository.findById(itemSubTypeId)
                .orElseThrow(() -> new ResourceNotFoundException("TypeSubType not found"));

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
        // Find the TypeSubType by ID
        TypeSubType itemSubType = itemSubTypeRepository.findById(itemSubTypeId)
                .orElseThrow(() -> new ResourceNotFoundException("TypeSubType not found"));

        // Clear all associated SpecComponentTypes
        itemSubType.getSpecComponentTypes().clear();

        // Save the updated TypeSubType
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

package com.omis.workshopManagementSystemOUSL.service.category.imple;

import com.omis.workshopManagementSystemOUSL.models.category.ItemSubType;
import com.omis.workshopManagementSystemOUSL.models.category.SpecComponentType;
import com.omis.workshopManagementSystemOUSL.payload.response.category_response.CategoryResponseDTO;
import com.omis.workshopManagementSystemOUSL.repository.category.ItemSubTypeRepository;
import com.omis.workshopManagementSystemOUSL.repository.category.SpecComponentTypeRepository;
import com.omis.workshopManagementSystemOUSL.service.category.SpecTemplateService;
import com.omis.workshopManagementSystemOUSL.utils.exeption_handler.exceptions.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

@Service
public class SpecTemplateServiceImple implements SpecTemplateService {

    @Autowired
    ItemSubTypeRepository itemSubTypeRepository;
    @Autowired
    SpecComponentTypeRepository specComponentTypeRepository;

    @Override
    public void addSpecComponentTypesToItemSubType(Long itemSubTypeId, List<Long> specComponentTypeIds) {
        // Find the ItemSubType by ID
        ItemSubType itemSubType = itemSubTypeRepository.findById(itemSubTypeId)
                .orElseThrow(() -> new ResourceNotFoundException("ItemSubType not found"));

        // Initialize the collection if it's null (important for lazy loading)
        if (itemSubType.getSpecComponentTypes() == null) {
            itemSubType.setSpecComponentTypes(new HashSet<>());
        }

        // Find the SpecComponentTypes by their IDs
        List<SpecComponentType> specComponentTypes = specComponentTypeRepository.findAllById(specComponentTypeIds);

        // Associate SpecComponentTypes with the ItemSubType
        itemSubType.getSpecComponentTypes().addAll(specComponentTypes);

        // Save the updated ItemSubType
        itemSubTypeRepository.save(itemSubType);
    }


    @Override
    public void removeSpecComponentTypesFromItemSubType(Long itemSubTypeId, List<Long> specComponentTypeIds) {
        // Find the ItemSubType by ID
        ItemSubType itemSubType = itemSubTypeRepository.findById(itemSubTypeId)
                .orElseThrow(() -> new ResourceNotFoundException("ItemSubType not found"));

        // Find the SpecComponentTypes by their IDs
        List<SpecComponentType> specComponentTypes = specComponentTypeRepository.findAllById(specComponentTypeIds);

        // Remove the associations between the ItemSubType and the SpecComponentTypes
        specComponentTypes.forEach(itemSubType.getSpecComponentTypes()::remove);

        // Save the updated ItemSubType
        itemSubTypeRepository.save(itemSubType);
    }

    @Override
    public List<CategoryResponseDTO> getSpecComponentTypesForItemSubType(Long itemSubTypeId) {
        // Find the ItemSubType by ID
        ItemSubType itemSubType = itemSubTypeRepository.findById(itemSubTypeId)
                .orElseThrow(() -> new ResourceNotFoundException("ItemSubType not found"));

        // Map the SpecComponentTypes to DTOs
        List<CategoryResponseDTO> specComponentTypeDTOs = new ArrayList<>();
        for (SpecComponentType specComponentType : itemSubType.getSpecComponentTypes()) {
            CategoryResponseDTO dto = new CategoryResponseDTO(
                    specComponentType.getId(),
                    specComponentType.getCategoryName()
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

        // Clear all associated SpecComponentTypes
        itemSubType.getSpecComponentTypes().clear();

        // Save the updated ItemSubType
        itemSubTypeRepository.save(itemSubType);
    }

    @Override
    public List<CategoryResponseDTO> getAllCategories() {
        return List.of();
    }

    @Override
    public CategoryResponseDTO editCategory(Long id, String newCategoryName) {
        return null;
    }

    @Override
    public CategoryResponseDTO deleteCategory(Long itemId) {
        return null;
    }
}

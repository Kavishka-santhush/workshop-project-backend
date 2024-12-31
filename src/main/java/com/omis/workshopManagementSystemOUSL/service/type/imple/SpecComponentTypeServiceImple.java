package com.omis.workshopManagementSystemOUSL.service.type.imple;

import com.omis.workshopManagementSystemOUSL.models.type.SpecComponentType;
import com.omis.workshopManagementSystemOUSL.payload.response.type_response.SpecComponentTypeResposeDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.type_response.TypeResponseDTO;
import com.omis.workshopManagementSystemOUSL.repository.type.ItemSubTypeRepository;
import com.omis.workshopManagementSystemOUSL.repository.type.SpecComponentTypeRepository;
import com.omis.workshopManagementSystemOUSL.service.type.SpecComponentTypeService;
import com.omis.workshopManagementSystemOUSL.utils.exeption_handler.exceptions.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class SpecComponentTypeServiceImple implements SpecComponentTypeService {
    @Autowired
    private SpecComponentTypeRepository specComponentTypeRepository;
    @Autowired
    private ItemSubTypeRepository itemSubTypeRepository;

    @Override
    public List<TypeResponseDTO> getAllCategories() {
        // Fetch all type SpecComponentTypes where isDeleted is false
        List<SpecComponentType> SpecComponentTypes = specComponentTypeRepository.findByIsDeletedFalse();

        // Convert to a list of TypeResponseDTO
        return SpecComponentTypes.stream()
                .map(SpecComponentType -> new SpecComponentTypeResposeDTO(SpecComponentType.getId(), SpecComponentType.getTypeName(), SpecComponentType.getNamingPostfix()))
                .collect(Collectors.toList());
    }

    public TypeResponseDTO deleteCategory(Long itemId) {
        // Find the type by ID, throw exception if not found
        SpecComponentType SpecComponentType = specComponentTypeRepository.findById(itemId)
                .orElseThrow(() -> new ResourceNotFoundException("Spec component type not found"));
        // Delete the type type from the repository
        SpecComponentType.setIsDeleted(true);
        // Save the updated SpecComponentType back to the repository
        SpecComponentType updatedInvoiceType = specComponentTypeRepository.save(SpecComponentType);
        // Return the response DTO containing details of the deleted type
        return new TypeResponseDTO(updatedInvoiceType.getId(), updatedInvoiceType.getTypeName());
    }

    @Override
    public TypeResponseDTO editCategory(Long id, String newCategoryName) {
        // Convert categoryName to lowercase for case-insensitive comparison
        String normalizedNewCategoryName = newCategoryName.toLowerCase();
        // Check if a type with the same name already exists
        specComponentTypeRepository.findByTypeNameIgnoreCase(normalizedNewCategoryName)
                .ifPresent(existingCategory -> {
                    throw new IllegalArgumentException("Spec component type already exists with name: " + normalizedNewCategoryName);
                });
        // Find the existing type by its id
        SpecComponentType SpecComponentType = specComponentTypeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Spec component type not found"));
        // Update the categoryName
        SpecComponentType.setTypeName(newCategoryName);
        // Save the updated SpecComponentType back to the repository
        SpecComponentType updatedSpecComponentType = specComponentTypeRepository.save(SpecComponentType);
        // Return the updated response DTO
        return new TypeResponseDTO(updatedSpecComponentType.getId(), updatedSpecComponentType.getTypeName());
    }

    @Override
    public TypeResponseDTO setCategory(String categoryName) {
        // Convert categoryName to lowercase for case-insensitive comparison
        String normalizedCategoryName = categoryName.toLowerCase();

        // Check if a type with the same name already exists
        specComponentTypeRepository.findByTypeNameIgnoreCase(normalizedCategoryName)
                .ifPresent(existingCategory -> {
                    throw new IllegalArgumentException("Spec component type already exists with name: " + normalizedCategoryName);
                });

        // Create a new Type object
        SpecComponentType SpecComponentType = new SpecComponentType();
        SpecComponentType.setTypeName(categoryName);

        SpecComponentType savedCategory = specComponentTypeRepository.save(SpecComponentType);
        return new TypeResponseDTO(savedCategory.getId(), savedCategory.getTypeName());
    }

    @Override
    public SpecComponentType getCategory(Long specComponentTypeId) {
        SpecComponentType specComponentType = specComponentTypeRepository.findById(specComponentTypeId)
                .orElseThrow(() -> new ResourceNotFoundException("Spec component type type not found"));
        return specComponentType;
    }

    @Override
    public List<Long> getSpecComponentTypeIdsByItemSubTypeId(Long itemSubTypeId) {
        return specComponentTypeRepository.findSpecComponentTypeIdsByItemSubTypeId(itemSubTypeId);
    }

    @Override
    public List<SpecComponentType> findAllByItemSubTypeId(Long itemSubTypeId) {






        return List.of();
    }


    public List<SpecComponentType> getSpecComponentsForItemSubType(Long itemSubTypeId) {
        // Retrieve SpecComponentType by its ID
        SpecComponentType specComponentType = specComponentTypeRepository.findAll(itemSubTypeId).orElse(null);

        // Return the associated ItemSubTypes
        if (specComponentType != null) {
            return specComponentType.getItemSubTypes(); // Get the itemSubTypes from the SpecComponentType
        } else {
            return null; // Return null or handle the case where SpecComponentType is not found
        }
    }



}

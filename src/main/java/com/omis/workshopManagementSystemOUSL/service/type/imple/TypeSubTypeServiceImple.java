package com.omis.workshopManagementSystemOUSL.service.type.imple;

import com.omis.workshopManagementSystemOUSL.models.type.TypeSubType;
import com.omis.workshopManagementSystemOUSL.models.type.TypeType;
import com.omis.workshopManagementSystemOUSL.payload.response.type_response.TypeResponseDTO;
import com.omis.workshopManagementSystemOUSL.repository.type.TypeSubTypeRepository;
import com.omis.workshopManagementSystemOUSL.repository.type.TypeTypeRepository;
import com.omis.workshopManagementSystemOUSL.service.type.TypeSubTypeService;
import com.omis.workshopManagementSystemOUSL.service.type.TypeTypeService;
import com.omis.workshopManagementSystemOUSL.utils.exeption_handler.exceptions.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TypeSubTypeServiceImple implements TypeSubTypeService {

    @Autowired
    private TypeSubTypeRepository itemSubTypeRepository;

    @Autowired
    private TypeTypeRepository itemTypeRepository;

    @Autowired
    TypeTypeService itemTypeService;

    @Override
    public List<TypeResponseDTO> getItemSubTypes(Long id) {
        // Fetch the itemType by its ID
        TypeType itemType = itemTypeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Type not found"));

        // Find all ItemSubTypes related to this itemType where isDeleted is false
        List<TypeSubType> itemSubTypes = itemSubTypeRepository.findByItemTypeAndIsDeletedFalse(itemType);

        // Convert the list of TypeSubType to TypeResponseDTO
        return itemSubTypes.stream()
                .map(subType -> new TypeResponseDTO(subType.getId(), subType.getTypeName()))
                .collect(Collectors.toList());
    }

    @Override
    public List<TypeResponseDTO> getAllCategories() {
        return List.of();
    }

    @Override
    public TypeResponseDTO editCategory(Long id, String newCategoryName) {
        // Convert categoryName to lowercase for case-insensitive comparison
        String normalizedNewCategoryName = newCategoryName.toLowerCase();
        // Check if a type with the same name already exists
        itemSubTypeRepository.findByTypeNameIgnoreCase(normalizedNewCategoryName)
                .ifPresent(existingCategory -> {
                    throw new IllegalArgumentException("Type already exists with name: " + normalizedNewCategoryName);
                });
        // Find the existing type by its id
        TypeSubType itemSubType = itemSubTypeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Type not found"));
        // Update the categoryName
        itemSubType.setTypeName(newCategoryName);
        // Save the updated itemType back to the repository
        TypeSubType updatedItemType = itemSubTypeRepository.save(itemSubType);
        // Return the updated response DTO
        return new TypeResponseDTO(updatedItemType.getId(), updatedItemType.getTypeName());
    }

    @Override
    public TypeResponseDTO deleteCategory(Long itemId) {
        // Find the type by ID, throw exception if not found
        TypeSubType itemSubType = itemSubTypeRepository.findById(itemId)
                .orElseThrow(() -> new ResourceNotFoundException("Type type not found"));
        // Delete the type type from the repository
        itemSubType.setIsDeleted(true);
        // Save the updated itemType back to the repository
        TypeSubType updatedItemType = itemSubTypeRepository.save(itemSubType);
        // Return the response DTO containing details of the deleted type
        return new TypeResponseDTO(updatedItemType.getId(), updatedItemType.getTypeName());
    }

    @Override
    public TypeResponseDTO setCategory(Long itemTypeId, String categoryName) {
        // Convert categoryName to lowercase for case-insensitive comparison
        String normalizedCategoryName = categoryName.toLowerCase();

        // Check if a type with the same name already exists
        itemSubTypeRepository.findByTypeNameIgnoreCase(normalizedCategoryName)
                .ifPresent(existingCategory -> {
                    throw new IllegalArgumentException("Type already exists with name: " + normalizedCategoryName);
                });

        // Create a new TypeSubType object
        TypeSubType itemSubType = new TypeSubType();
        itemSubType.setItemType(itemTypeService.getCategory(itemTypeId));
        itemSubType.setTypeName(categoryName);  // Save the original case

        // Save the new type to the repository
        TypeSubType savedCategory = itemSubTypeRepository.save(itemSubType);

        // Return the response DTO
        return new TypeResponseDTO(savedCategory.getId(), savedCategory.getTypeName());
    }


}

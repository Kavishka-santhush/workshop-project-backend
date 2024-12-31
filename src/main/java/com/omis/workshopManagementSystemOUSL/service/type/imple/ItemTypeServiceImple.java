package com.omis.workshopManagementSystemOUSL.service.type.imple;

import com.omis.workshopManagementSystemOUSL.models.type.ItemType;
import com.omis.workshopManagementSystemOUSL.payload.response.type_response.SubTypeResponseDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.type_response.TypeResponseDTO;
import com.omis.workshopManagementSystemOUSL.repository.type.ItemTypeRepository;
import com.omis.workshopManagementSystemOUSL.service.type.ItemTypeService;
import com.omis.workshopManagementSystemOUSL.utils.exeption_handler.exceptions.ResourceNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class ItemTypeServiceImple implements ItemTypeService {

    @Autowired
    private ItemTypeRepository itemTypeRepository;

    @Override
    public List<TypeResponseDTO> getAllCategories() {
        // Fetch all type types where isDeleted is false
        List<ItemType> itemTypes = itemTypeRepository.findByIsDeletedFalse();

        // Convert to a list of TypeResponseDTO
        List<TypeResponseDTO> typeResponseDTOS = itemTypes.stream()
                .map(itemType -> new TypeResponseDTO(itemType.getId(), itemType.getTypeName()))
                .collect(Collectors.toList());
        typeResponseDTOS.sort(Comparator.comparing(TypeResponseDTO::getId));
        return typeResponseDTOS;
    }

    @Override
    public TypeResponseDTO setCategory(String categoryName) {
        // Convert categoryName to lowercase for case-insensitive comparison
        String normalizedCategoryName = categoryName.toLowerCase();

        // Check if a type with the same name already exists
        itemTypeRepository.findByTypeNameIgnoreCase(normalizedCategoryName)
                .ifPresent(existingCategory -> {
                    throw new IllegalArgumentException("Type already exists with name: " + normalizedCategoryName);
                });

        // Create a new Type object
        ItemType itemType = new ItemType();
        itemType.setTypeName(categoryName);

        ItemType savedCategory = itemTypeRepository.save(itemType);
        return new TypeResponseDTO(savedCategory.getId(), savedCategory.getTypeName());
    }

    @Override
    public ItemType getCategory(Long id) {
        return itemTypeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("ItemType not found"));
    }

    public TypeResponseDTO deleteCategory(Long itemId) {
        // Find the type by ID, throw exception if not found
        ItemType itemType = itemTypeRepository.findById(itemId)
                .orElseThrow(() -> new ResourceNotFoundException("Type type not found"));
        // Delete the type type from the repository
        itemType.setIsDeleted(true);
        // Save the updated itemType back to the repository
        ItemType updatedItemType = itemTypeRepository.save(itemType);
        // Return the response DTO containing details of the deleted type
        return new TypeResponseDTO(updatedItemType.getId(), updatedItemType.getTypeName());
    }

    @Override
    public TypeResponseDTO editCategory(Long id, String newCategoryName) {
        // Convert categoryName to lowercase for case-insensitive comparison
        String normalizedNewCategoryName = newCategoryName.toLowerCase();
        // Check if a type with the same name already exists
        itemTypeRepository.findByTypeNameIgnoreCase(normalizedNewCategoryName)
                .ifPresent(existingCategory -> {
                    throw new IllegalArgumentException("Type already exists with name: " + normalizedNewCategoryName);
                });
        // Find the existing type by its id
        ItemType itemType = itemTypeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Type not found"));
        // Update the categoryName
        itemType.setTypeName(newCategoryName);
        // Save the updated itemType back to the repository
        ItemType updatedItemType = itemTypeRepository.save(itemType);
        // Return the updated response DTO
        return new TypeResponseDTO(updatedItemType.getId(), updatedItemType.getTypeName());
    }
}

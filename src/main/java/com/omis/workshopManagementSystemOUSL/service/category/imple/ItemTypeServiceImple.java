package com.omis.workshopManagementSystemOUSL.service.category.imple;

import com.omis.workshopManagementSystemOUSL.models.category.ItemType;
import com.omis.workshopManagementSystemOUSL.payload.response.category_response.CategoryResponseDTO;
import com.omis.workshopManagementSystemOUSL.repository.category.ItemTypeRepository;
import com.omis.workshopManagementSystemOUSL.service.category.ItemTypeService;
import com.omis.workshopManagementSystemOUSL.utils.exeption_handler.exceptions.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ItemTypeServiceImple implements ItemTypeService {

    @Autowired
    private ItemTypeRepository itemTypeRepository;

    @Override
    public List<CategoryResponseDTO> getAllCategories() {
        // Fetch all item subtypes where isDeleted is false
        List<ItemType> itemTypes = itemTypeRepository.findByIsDeletedFalse();

        // Convert to a list of CategoryResponseDTO
        return itemTypes.stream()
                .map(itemType -> new CategoryResponseDTO(itemType.getId(), itemType.getCategoryName()))
                .collect(Collectors.toList());
    }

    @Override
    public CategoryResponseDTO setCategory(String categoryName) {
        // Convert categoryName to lowercase for case-insensitive comparison
        String normalizedCategoryName = categoryName.toLowerCase();

        // Check if a category with the same name already exists
        itemTypeRepository.findByCategoryNameIgnoreCase(normalizedCategoryName)
                .ifPresent(existingCategory -> {
                    throw new IllegalArgumentException("Category already exists with name: " + normalizedCategoryName);
                });

        // Create a new Category object
        ItemType itemType = new ItemType();
        itemType.setCategoryName(categoryName);

        ItemType savedCategory = itemTypeRepository.save(itemType);
        return new CategoryResponseDTO(savedCategory.getId(), savedCategory.getCategoryName());
    }

    @Override
    public ItemType getCategory(Long id) {
        return itemTypeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("ItemType not found"));
    }

    public CategoryResponseDTO deleteCategory(Long itemId) {
        // Find the item by ID, throw exception if not found
        ItemType itemType = itemTypeRepository.findById(itemId)
                .orElseThrow(() -> new ResourceNotFoundException("Item type not found"));
        // Delete the item type from the repository
        itemType.setIsDeleted(true);
        // Save the updated itemType back to the repository
        ItemType updatedItemType = itemTypeRepository.save(itemType);
        // Return the response DTO containing details of the deleted item
        return new CategoryResponseDTO(updatedItemType.getId(), updatedItemType.getCategoryName());
    }

    @Override
    public CategoryResponseDTO editCategory(Long id, String newCategoryName) {
        // Convert categoryName to lowercase for case-insensitive comparison
        String normalizedNewCategoryName = newCategoryName.toLowerCase();
        // Check if a category with the same name already exists
        itemTypeRepository.findByCategoryNameIgnoreCase(normalizedNewCategoryName)
                .ifPresent(existingCategory -> {
                    throw new IllegalArgumentException("Category already exists with name: " + normalizedNewCategoryName);
                });
        // Find the existing category by its id
        ItemType itemType = itemTypeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found"));
        // Update the categoryName
        itemType.setCategoryName(newCategoryName);
        // Save the updated itemType back to the repository
        ItemType updatedItemType = itemTypeRepository.save(itemType);
        // Return the updated response DTO
        return new CategoryResponseDTO(updatedItemType.getId(), updatedItemType.getCategoryName());
    }
}

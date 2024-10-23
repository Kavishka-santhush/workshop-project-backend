package com.omis.workshopManagementSystemOUSL.service.category.imple;

import com.omis.workshopManagementSystemOUSL.models.category.ItemSubType;
import com.omis.workshopManagementSystemOUSL.models.category.SpecComponentType;
import com.omis.workshopManagementSystemOUSL.payload.response.category_response.CategoryResponseDTO;
import com.omis.workshopManagementSystemOUSL.repository.category.ItemSubTypeRepository;
import com.omis.workshopManagementSystemOUSL.repository.category.SpecComponentTypeRepository;
import com.omis.workshopManagementSystemOUSL.service.category.SpecComponentTypeService;
import com.omis.workshopManagementSystemOUSL.utils.exeption_handler.exceptions.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class SpecComponentTypeServiceImple implements SpecComponentTypeService {
    @Autowired
    private SpecComponentTypeRepository specComponentTypeRepository;
    @Autowired
    private ItemSubTypeRepository itemSubTypeRepository;

    @Override
    public List<CategoryResponseDTO> getAllCategories() {
        // Fetch all item SpecComponentTypes where isDeleted is false
        List<SpecComponentType> SpecComponentTypes = specComponentTypeRepository.findByIsDeletedFalse();

        // Convert to a list of CategoryResponseDTO
        return SpecComponentTypes.stream()
                .map(SpecComponentType -> new CategoryResponseDTO(SpecComponentType.getId(), SpecComponentType.getCategoryName()))
                .collect(Collectors.toList());
    }

    public CategoryResponseDTO deleteCategory(Long itemId) {
        // Find the item by ID, throw exception if not found
        SpecComponentType SpecComponentType = specComponentTypeRepository.findById(itemId)
                .orElseThrow(() -> new ResourceNotFoundException("Item type not found"));
        // Delete the item type from the repository
        SpecComponentType.setIsDeleted(true);
        // Save the updated SpecComponentType back to the repository
        SpecComponentType updatedInvoiceType = specComponentTypeRepository.save(SpecComponentType);
        // Return the response DTO containing details of the deleted item
        return new CategoryResponseDTO(updatedInvoiceType.getId(), updatedInvoiceType.getCategoryName());
    }

    @Override
    public CategoryResponseDTO editCategory(Long id, String newCategoryName) {
        // Convert categoryName to lowercase for case-insensitive comparison
        String normalizedNewCategoryName = newCategoryName.toLowerCase();
        // Check if a category with the same name already exists
        specComponentTypeRepository.findByCategoryNameIgnoreCase(normalizedNewCategoryName)
                .ifPresent(existingCategory -> {
                    throw new IllegalArgumentException("Category already exists with name: " + normalizedNewCategoryName);
                });
        // Find the existing category by its id
        SpecComponentType SpecComponentType = specComponentTypeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found"));
        // Update the categoryName
        SpecComponentType.setCategoryName(newCategoryName);
        // Save the updated SpecComponentType back to the repository
        SpecComponentType updatedSpecComponentType = specComponentTypeRepository.save(SpecComponentType);
        // Return the updated response DTO
        return new CategoryResponseDTO(updatedSpecComponentType.getId(), updatedSpecComponentType.getCategoryName());
    }

    @Override
    public CategoryResponseDTO setCategory(String categoryName) {
        // Convert categoryName to lowercase for case-insensitive comparison
        String normalizedCategoryName = categoryName.toLowerCase();

        // Check if a category with the same name already exists
        specComponentTypeRepository.findByCategoryNameIgnoreCase(normalizedCategoryName)
                .ifPresent(existingCategory -> {
                    throw new IllegalArgumentException("Category already exists with name: " + normalizedCategoryName);
                });

        // Create a new Category object
        SpecComponentType SpecComponentType = new SpecComponentType();
        SpecComponentType.setCategoryName(categoryName);

        SpecComponentType savedCategory = specComponentTypeRepository.save(SpecComponentType);
        return new CategoryResponseDTO(savedCategory.getId(), savedCategory.getCategoryName());
    }
}

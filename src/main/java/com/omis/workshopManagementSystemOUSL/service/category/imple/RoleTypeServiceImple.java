package com.omis.workshopManagementSystemOUSL.service.category.imple;

import com.omis.workshopManagementSystemOUSL.models.category.RoleType;
import com.omis.workshopManagementSystemOUSL.payload.response.category_response.CategoryResponseDTO;
import com.omis.workshopManagementSystemOUSL.repository.category.RoleTypeRepository;
import com.omis.workshopManagementSystemOUSL.service.category.RoleTypeService;
import com.omis.workshopManagementSystemOUSL.utils.exeption_handler.exceptions.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class RoleTypeServiceImple implements RoleTypeService {

    @Autowired
    private RoleTypeRepository roleTypeRepository;

    @Override
    public List<CategoryResponseDTO> getAllCategories() {
        // Fetch all item invoiceTypes where isDeleted is false
        List<RoleType> roleTypes = roleTypeRepository.findByIsDeletedFalse();

        // Convert to a list of CategoryResponseDTO
        return roleTypes.stream()
                .map(roleType -> new CategoryResponseDTO(roleType.getId(), roleType.getCategoryName()))
                .collect(Collectors.toList());
    }

    public CategoryResponseDTO deleteCategory(Long itemId) {
        // Find the item by ID, throw exception if not found
        RoleType roleType = roleTypeRepository.findById(itemId)
                .orElseThrow(() -> new ResourceNotFoundException("Item type not found"));
        // Delete the item type from the repository
        roleType.setIsDeleted(true);
        // Save the updated invoiceType back to the repository
        RoleType updatedRoleType = roleTypeRepository.save(roleType);
        // Return the response DTO containing details of the deleted item
        return new CategoryResponseDTO(updatedRoleType.getId(), updatedRoleType.getCategoryName());
    }

    @Override
    public CategoryResponseDTO editCategory(Long id, String newCategoryName) {
        // Convert categoryName to lowercase for case-insensitive comparison
        String normalizedNewCategoryName = newCategoryName.toLowerCase();
        // Check if a category with the same name already exists
        roleTypeRepository.findByCategoryNameIgnoreCase(normalizedNewCategoryName)
                .ifPresent(existingCategory -> {
                    throw new IllegalArgumentException("Category already exists with name: " + normalizedNewCategoryName);
                });
        // Find the existing category by its id
        RoleType roleType = roleTypeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found"));
        // Update the categoryName
        roleType.setCategoryName(newCategoryName);
        // Save the updated invoiceType back to the repository
        RoleType updatedRoleType = roleTypeRepository.save(roleType);
        // Return the updated response DTO
        return new CategoryResponseDTO(updatedRoleType.getId(), updatedRoleType.getCategoryName());
    }

    @Override
    public CategoryResponseDTO setCategory(String categoryName) {
        // Convert categoryName to lowercase for case-insensitive comparison
        String normalizedCategoryName = categoryName.toLowerCase();

        // Check if a category with the same name already exists
        roleTypeRepository.findByCategoryNameIgnoreCase(normalizedCategoryName)
                .ifPresent(existingCategory -> {
                    throw new IllegalArgumentException("Category already exists with name: " + normalizedCategoryName);
                });

        // Create a new Category object
        RoleType roleType = new RoleType();
        roleType.setCategoryName(categoryName);

        RoleType savedCategory = roleTypeRepository.save(roleType);
        return new CategoryResponseDTO(savedCategory.getId(), savedCategory.getCategoryName());
    }
}

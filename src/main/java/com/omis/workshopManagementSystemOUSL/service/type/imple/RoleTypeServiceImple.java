package com.omis.workshopManagementSystemOUSL.service.type.imple;

import com.omis.workshopManagementSystemOUSL.models.type.RoleType;
import com.omis.workshopManagementSystemOUSL.payload.response.type_response.TypeResponseDTO;
import com.omis.workshopManagementSystemOUSL.repository.type.RoleTypeRepository;
import com.omis.workshopManagementSystemOUSL.service.type.RoleTypeService;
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
    public List<TypeResponseDTO> getAllCategories() {
        // Fetch all type invoiceTypes where isDeleted is false
        List<RoleType> roleTypes = roleTypeRepository.findByIsDeletedFalse();

        // Convert to a list of TypeResponseDTO
        return roleTypes.stream()
                .map(roleType -> new TypeResponseDTO(roleType.getId(), roleType.getTypeName()))
                .collect(Collectors.toList());
    }

    public TypeResponseDTO deleteCategory(Long itemId) {
        // Find the type by ID, throw exception if not found
        RoleType roleType = roleTypeRepository.findById(itemId)
                .orElseThrow(() -> new ResourceNotFoundException("Type type not found"));
        // Delete the type type from the repository
        roleType.setIsDeleted(true);
        // Save the updated invoiceType back to the repository
        RoleType updatedRoleType = roleTypeRepository.save(roleType);
        // Return the response DTO containing details of the deleted type
        return new TypeResponseDTO(updatedRoleType.getId(), updatedRoleType.getTypeName());
    }

    @Override
    public TypeResponseDTO editCategory(Long id, String newCategoryName) {
        // Convert categoryName to lowercase for case-insensitive comparison
        String normalizedNewCategoryName = newCategoryName.toLowerCase();
        // Check if a type with the same name already exists
        roleTypeRepository.findByTypeNameIgnoreCase(normalizedNewCategoryName)
                .ifPresent(existingCategory -> {
                    throw new IllegalArgumentException("Type already exists with name: " + normalizedNewCategoryName);
                });
        // Find the existing type by its id
        RoleType roleType = roleTypeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Type not found"));
        // Update the categoryName
        roleType.setTypeName(newCategoryName);
        // Save the updated invoiceType back to the repository
        RoleType updatedRoleType = roleTypeRepository.save(roleType);
        // Return the updated response DTO
        return new TypeResponseDTO(updatedRoleType.getId(), updatedRoleType.getTypeName());
    }

    @Override
    public TypeResponseDTO setCategory(String categoryName) {
        // Convert categoryName to lowercase for case-insensitive comparison
        String normalizedCategoryName = categoryName.toLowerCase();

        // Check if a type with the same name already exists
        roleTypeRepository.findByTypeNameIgnoreCase(normalizedCategoryName)
                .ifPresent(existingCategory -> {
                    throw new IllegalArgumentException("Type already exists with name: " + normalizedCategoryName);
                });

        // Create a new Type object
        RoleType roleType = new RoleType();
        roleType.setTypeName(categoryName);

        RoleType savedCategory = roleTypeRepository.save(roleType);
        return new TypeResponseDTO(savedCategory.getId(), savedCategory.getTypeName());
    }
}

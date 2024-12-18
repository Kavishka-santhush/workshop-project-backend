package com.omis.workshopManagementSystemOUSL.service.type.imple;

import com.omis.workshopManagementSystemOUSL.models.type.SubCategoryType;
import com.omis.workshopManagementSystemOUSL.models.type.SpecComponentType;
import com.omis.workshopManagementSystemOUSL.payload.response.type_response.TypeResponseDTO;
import com.omis.workshopManagementSystemOUSL.repository.type.SpecComponentTypeRepository;
import com.omis.workshopManagementSystemOUSL.repository.type.SubCategoryTypeRepository;
import com.omis.workshopManagementSystemOUSL.service.type.SpecComponentTypeService;
import com.omis.workshopManagementSystemOUSL.service.type.SubCategoryTypeService;
import com.omis.workshopManagementSystemOUSL.utils.exeption_handler.exceptions.ResourceNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class SubCategoryTypeServiceImple implements SubCategoryTypeService {

    @Autowired
    SubCategoryTypeRepository subCategoryTypeRepository;
    @Autowired
    SpecComponentTypeRepository specComponentTypeRepository;
    @Autowired
    SpecComponentTypeService specComponentTypeService;

    @Override
    public List<TypeResponseDTO> getAllCategories() {
        return List.of();
    }

    @Override
    public List<TypeResponseDTO> getSubCategoryTypes(Long id) {
        // Fetch the specComponentType by its ID
        SpecComponentType specComponentType = specComponentTypeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Sub category type not found"));

        // Find all SubCategoryTypes related to this specComponentType where isDeleted is false
        List<SubCategoryType> subCategoryTypes = subCategoryTypeRepository.findBySpecComponentTypeAndIsDeletedFalse(specComponentType);

        // Convert the list of SubCategoryType to TypeResponseDTO
        return subCategoryTypes.stream()
                .map(subCategoryType -> new TypeResponseDTO(subCategoryType.getId(), subCategoryType.getTypeName()))
                .collect(Collectors.toList());
    }

    @Override
    public TypeResponseDTO editCategory(Long id, String newCategoryName) {
        // Convert categoryName to lowercase for case-insensitive comparison
        String normalizedNewCategoryName = newCategoryName.toLowerCase();
        // Check if a type with the same name already exists
        subCategoryTypeRepository.findByTypeNameIgnoreCase(normalizedNewCategoryName)
                .ifPresent(existingCategory -> {
                    throw new IllegalArgumentException("Sub category type already exists with name: " + normalizedNewCategoryName);
                });
        // Find the existing type by its id
        SubCategoryType subCategoryType = subCategoryTypeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Sub category type not found"));
        // Update the categoryName
        subCategoryType.setTypeName(newCategoryName);
        // Save the updated specComponentType back to the repository
        SubCategoryType updatedSpecComponentType = subCategoryTypeRepository.save(subCategoryType);
        // Return the updated response DTO
        return new TypeResponseDTO(updatedSpecComponentType.getId(), updatedSpecComponentType.getTypeName());
    }

    @Override
    public TypeResponseDTO deleteCategory(Long itemId) {
        // Find the type by ID, throw exception if not found
        SubCategoryType subCategoryType = subCategoryTypeRepository.findById(itemId)
                .orElseThrow(() -> new ResourceNotFoundException("Sub category type not found"));
        // Delete the type type from the repository
        subCategoryType.setIsDeleted(true);
        // Save the updated specComponentType back to the repository
        SubCategoryType updatedSpecComponentType = subCategoryTypeRepository.save(subCategoryType);
        // Return the response DTO containing details of the deleted type
        return new TypeResponseDTO(updatedSpecComponentType.getId(), updatedSpecComponentType.getTypeName());
    }

    @Override
    public TypeResponseDTO setCategory(Long specComponentTypeId, String categoryName) {
        // Convert categoryName to lowercase for case-insensitive comparison
        String normalizedCategoryName = categoryName.toLowerCase();

        // Check if a type with the same name already exists
        subCategoryTypeRepository.findByTypeNameIgnoreCaseAndSpecComponentTypeId(normalizedCategoryName, specComponentTypeId)
                .ifPresent(existingCategory -> {
                    throw new IllegalArgumentException("Sub category type already exists with name: " + normalizedCategoryName);
                });

        // Create a new SubCategoryType object
        SubCategoryType subCategoryType = new SubCategoryType();
        subCategoryType.setSpecComponentType(specComponentTypeService.getCategory(specComponentTypeId));
        subCategoryType.setTypeName(categoryName);  // Save the original case

        // Save the new type to the repository
        SubCategoryType savedCategory = subCategoryTypeRepository.save(subCategoryType);

        // Return the response DTO
        return new TypeResponseDTO(savedCategory.getId(), savedCategory.getTypeName());
    }

    @Override
    public List<TypeResponseDTO> findCategoryByName(Long specComponentTypeId, String userInput) {
        Pageable pageable = PageRequest.of(0, 5); // Page 0, max 5 results
        List<SubCategoryType> subCategoryTypes = subCategoryTypeRepository.findBySpecComponentTypeIdAndTypeNameIgnoreCaseContaining(specComponentTypeId, userInput, pageable);

        return subCategoryTypes.stream()
                .map(subCategoryType -> new TypeResponseDTO(subCategoryType.getId(), subCategoryType.getTypeName()))
                .collect(Collectors.toList());
    }


}

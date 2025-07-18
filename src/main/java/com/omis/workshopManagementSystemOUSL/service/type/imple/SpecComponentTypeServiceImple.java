//package com.omis.workshopManagementSystemOUSL.service.type.imple;
//
//import com.omis.workshopManagementSystemOUSL.models.type.SpecComponentType;
//import com.omis.workshopManagementSystemOUSL.payload.response.type_response.SpecComponentTypeResposeDTO;
//import com.omis.workshopManagementSystemOUSL.payload.response.type_response.TypeResponseDTO;
//import com.omis.workshopManagementSystemOUSL.repository.type.ItemSubTypeRepository;
//import com.omis.workshopManagementSystemOUSL.repository.type.SpecComponentTypeRepository;
//import com.omis.workshopManagementSystemOUSL.service.type.SpecComponentTypeService;
//import com.omis.workshopManagementSystemOUSL.utils.exeption_handler.exceptions.ResourceNotFoundException;
//import jakarta.transaction.Transactional;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.data.repository.query.Param;
//import org.springframework.stereotype.Service;
//
//import java.util.Comparator;
//import java.util.List;
//import java.util.stream.Collectors;
//
//@Service
//@Transactional
//public class SpecComponentTypeServiceImple implements SpecComponentTypeService {
//    @Autowired
//    private SpecComponentTypeRepository specComponentTypeRepository;
//    @Autowired
//    private ItemSubTypeRepository itemSubTypeRepository;
//
//    @Override
//    public List<TypeResponseDTO> getAllCategories() {
//        // Fetch all type SpecComponentTypes where isDeleted is false
//        List<SpecComponentType> SpecComponentTypes = specComponentTypeRepository.findByIsDeletedFalse();
//
//        // Convert to a list of TypeResponseDTO
//        List<TypeResponseDTO> typeResponseDTOS = SpecComponentTypes.stream()
//                .map(SpecComponentType -> new SpecComponentTypeResposeDTO(SpecComponentType.getId(), SpecComponentType.getTypeName(), SpecComponentType.getNamingPostfix()))
//                .collect(Collectors.toList());
//        typeResponseDTOS.sort(Comparator.comparing(TypeResponseDTO::getId));
//        return typeResponseDTOS;
//    }
//
//    public TypeResponseDTO deleteCategory(Long itemId) {
//        // Find the type by ID, throw exception if not found
//        SpecComponentType SpecComponentType = specComponentTypeRepository.findById(itemId)
//                .orElseThrow(() -> new ResourceNotFoundException("Spec component type not found"));
//        // Delete the type type from the repository
//        SpecComponentType.setIsDeleted(true);
//        // Save the updated SpecComponentType back to the repository
//        SpecComponentType updatedInvoiceType = specComponentTypeRepository.save(SpecComponentType);
//        // Return the response DTO containing details of the deleted type
//        return new TypeResponseDTO(updatedInvoiceType.getId(), updatedInvoiceType.getTypeName());
//    }
//
//    @Override
//    public TypeResponseDTO editCategory(Long id, String newCategoryName) {
//        // Convert categoryName to lowercase for case-insensitive comparison
//        String normalizedNewCategoryName = newCategoryName.toLowerCase();
//        // Check if a type with the same name already exists
//        specComponentTypeRepository.findByTypeNameIgnoreCase(normalizedNewCategoryName)
//                .ifPresent(existingCategory -> {
//                    throw new IllegalArgumentException("Spec component type already exists with name: " + normalizedNewCategoryName);
//                });
//        // Find the existing type by its id
//        SpecComponentType SpecComponentType = specComponentTypeRepository.findById(id)
//                .orElseThrow(() -> new ResourceNotFoundException("Spec component type not found"));
//        // Update the categoryName
//        SpecComponentType.setTypeName(newCategoryName);
//        // Save the updated SpecComponentType back to the repository
//        SpecComponentType updatedSpecComponentType = specComponentTypeRepository.save(SpecComponentType);
//        // Return the updated response DTO
//        return new TypeResponseDTO(updatedSpecComponentType.getId(), updatedSpecComponentType.getTypeName());
//    }
//
//    @Override
//    public TypeResponseDTO setCategory(String categoryName) {
//        // Convert categoryName to lowercase for case-insensitive comparison
//        String normalizedCategoryName = categoryName.toLowerCase();
//
//        // Check if a type with the same name already exists
//        specComponentTypeRepository.findByTypeNameIgnoreCase(normalizedCategoryName)
//                .ifPresent(existingCategory -> {
//                    throw new IllegalArgumentException("Spec component type already exists with name: " + normalizedCategoryName);
//                });
//
//        // Create a new Type object
//        SpecComponentType SpecComponentType = new SpecComponentType();
//        SpecComponentType.setTypeName(categoryName);
//
//        SpecComponentType savedCategory = specComponentTypeRepository.save(SpecComponentType);
//        return new TypeResponseDTO(savedCategory.getId(), savedCategory.getTypeName());
//    }
//
//    @Override
//    public SpecComponentType getCategory(Long specComponentTypeId) {
//        SpecComponentType specComponentType = specComponentTypeRepository.findById(specComponentTypeId)
//                .orElseThrow(() -> new ResourceNotFoundException("Spec component type type not found"));
//        return specComponentType;
//    }
//
//    @Override
//    public List<Long> getSpecComponentTypeIdsByItemSubTypeId(Long itemSubTypeId) {
//        return specComponentTypeRepository.findSpecComponentTypeIdsByItemSubTypeId(itemSubTypeId);
//    }
//
//    @Override
//    public Integer getCountSpecComponentTypeId(Long specComponentTypeId) {
//        return specComponentTypeRepository.findCountSpecComponentTypeId(specComponentTypeId);
//    }
//
//}



package com.omis.workshopManagementSystemOUSL.service.type.imple;

import com.omis.workshopManagementSystemOUSL.models.type.SpecComponentType;
import com.omis.workshopManagementSystemOUSL.payload.response.type_response.SpecComponentTypeResposeDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.type_response.TypeResponseDTO;
import com.omis.workshopManagementSystemOUSL.repository.type.ItemSubTypeRepository;
import com.omis.workshopManagementSystemOUSL.repository.type.SpecComponentTypeRepository;
import com.omis.workshopManagementSystemOUSL.service.type.SpecComponentTypeService;
import com.omis.workshopManagementSystemOUSL.utils.exeption_handler.exceptions.ResourceNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class SpecComponentTypeServiceImple implements SpecComponentTypeService {
    @Autowired
    private SpecComponentTypeRepository specComponentTypeRepository;
    @Autowired
    private ItemSubTypeRepository itemSubTypeRepository;

    @Override
    public List<TypeResponseDTO> getAllCategories() {
        // Fetch all type SpecComponentTypes where isDeleted is false
        List<SpecComponentType> specComponentTypes = specComponentTypeRepository.findByIsDeletedFalse();

        // Convert to a list of TypeResponseDTO
        List<TypeResponseDTO> typeResponseDTOS = specComponentTypes.stream()
                .map(specComponentType -> new SpecComponentTypeResposeDTO(
                        specComponentType.getId(),
                        specComponentType.getTypeName(),
                        specComponentType.getNamingPostfix()))
                .sorted(Comparator.comparing(TypeResponseDTO::getId))
                .collect(Collectors.toList());
        return typeResponseDTOS;
    }

    @Override
    public TypeResponseDTO deleteCategory(Long itemId) {
        // Find the type by ID, throw exception if not found
        SpecComponentType specComponentType = specComponentTypeRepository.findById(itemId)
                .orElseThrow(() -> new ResourceNotFoundException("Spec component type not found"));
        // Delete the type type from the repository
        specComponentType.setIsDeleted(true);
        // Save the updated SpecComponentType back to the repository
        SpecComponentType updatedSpecComponentType = specComponentTypeRepository.save(specComponentType);
        // Return the response DTO containing details of the deleted type
        return new TypeResponseDTO(updatedSpecComponentType.getId(), updatedSpecComponentType.getTypeName());
    }

    @Override
    public TypeResponseDTO editCategory(Long id, String newCategoryName) {
        // Convert categoryName to lowercase for case-insensitive comparison
        String normalizedNewCategoryName = newCategoryName.toLowerCase();

        // Check if a type with the same name already exists
        specComponentTypeRepository.findByTypeNameIgnoreCaseAndIsDeletedFalse(normalizedNewCategoryName)
                .ifPresent(existingCategory -> {
                    throw new IllegalArgumentException("Spec component type already exists with name: " + newCategoryName);
                });
        // Find the existing type by its id
        SpecComponentType specComponentType = specComponentTypeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Spec component type not found"));
        // Update the categoryName
        specComponentType.setTypeName(newCategoryName);
        // Save the updated SpecComponentType back to the repository
        SpecComponentType updatedSpecComponentType = specComponentTypeRepository.save(specComponentType);

        // Return the updated response DTO
        return new TypeResponseDTO(updatedSpecComponentType.getId(), updatedSpecComponentType.getTypeName());
    }

    @Override
    public TypeResponseDTO setCategory(String categoryName) {
        // Convert categoryName to lowercase for case-insensitive comparison
        String normalizedCategoryName = categoryName.toLowerCase();

        // Check if a type with the same name already exists
        specComponentTypeRepository.findByTypeNameIgnoreCaseAndIsDeletedFalse(normalizedCategoryName)
                .ifPresent(existingCategory -> {
                    throw new IllegalArgumentException("Spec component type already exists with name: " + categoryName);
                });

        // Create a new Type object
        SpecComponentType specComponentType = new SpecComponentType();
        specComponentType.setTypeName(categoryName);
        SpecComponentType savedCategory = specComponentTypeRepository.save(specComponentType);
        return new TypeResponseDTO(savedCategory.getId(), savedCategory.getTypeName());
    }

    @Override
    public SpecComponentType getCategory(Long specComponentTypeId) {
        return specComponentTypeRepository.findById(specComponentTypeId)
                .orElseThrow(() -> new ResourceNotFoundException("Spec component type not found"));
    }

    @Override
    public List<Long> getSpecComponentTypeIdsByItemSubTypeId(Long itemSubTypeId) {
        return specComponentTypeRepository.findSpecComponentTypeIdsByItemSubTypeId(itemSubTypeId);
    }

    @Override
    public Integer getCountSpecComponentTypeId(Long specComponentTypeId) {
        return specComponentTypeRepository.findCountSpecComponentTypeId(specComponentTypeId);
    }
}
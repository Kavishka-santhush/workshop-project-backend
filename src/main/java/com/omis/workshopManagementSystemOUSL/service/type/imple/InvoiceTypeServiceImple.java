package com.omis.workshopManagementSystemOUSL.service.type.imple;

import com.omis.workshopManagementSystemOUSL.models.type.InvoiceType;
import com.omis.workshopManagementSystemOUSL.payload.response.specification_response.SpecificationResponseDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.type_response.TypeResponseDTO;
import com.omis.workshopManagementSystemOUSL.repository.type.InvoiceTypeRepository;
import com.omis.workshopManagementSystemOUSL.service.type.InvoiceTypeService;
import com.omis.workshopManagementSystemOUSL.utils.exeption_handler.exceptions.ResourceNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class InvoiceTypeServiceImple implements InvoiceTypeService {
    @Autowired
    private InvoiceTypeRepository invoiceTypeRepository;

    @Override
    public List<TypeResponseDTO> getAllCategories() {
        // Fetch all type invoiceTypes where isDeleted is false
        List<InvoiceType> invoiceTypes = invoiceTypeRepository.findByIsDeletedFalse();

        // Convert to a list of TypeResponseDTO
        List<TypeResponseDTO> typeResponseDTOS = invoiceTypes.stream()
                .map(invoiceType -> new TypeResponseDTO(invoiceType.getId(), invoiceType.getTypeName()))
                .collect(Collectors.toList());
        typeResponseDTOS.sort(Comparator.comparing(TypeResponseDTO::getId));
        return typeResponseDTOS;
    }

    public TypeResponseDTO deleteCategory(Long itemId) {
        // Find the type by ID, throw exception if not found
        InvoiceType invoiceType = invoiceTypeRepository.findById(itemId)
                .orElseThrow(() -> new ResourceNotFoundException("Type type not found"));
        // Delete the type type from the repository
        invoiceType.setIsDeleted(true);
        // Save the updated invoiceType back to the repository
        InvoiceType updatedInvoiceType = invoiceTypeRepository.save(invoiceType);
        // Return the response DTO containing details of the deleted type
        return new TypeResponseDTO(updatedInvoiceType.getId(), updatedInvoiceType.getTypeName());
    }

    @Override
    public TypeResponseDTO editCategory(Long id, String newCategoryName) {
        // Convert categoryName to lowercase for case-insensitive comparison
        String normalizedNewCategoryName = newCategoryName.toLowerCase();
        // Check if a type with the same name already exists
        invoiceTypeRepository.findByTypeNameIgnoreCase(normalizedNewCategoryName)
                .ifPresent(existingCategory -> {
                    throw new IllegalArgumentException("Type already exists with name: " + normalizedNewCategoryName);
                });
        // Find the existing type by its id
        InvoiceType invoiceType = invoiceTypeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Type not found"));
        // Update the categoryName
        invoiceType.setTypeName(newCategoryName);
        // Save the updated invoiceType back to the repository
        InvoiceType updatedinvoiceType = invoiceTypeRepository.save(invoiceType);
        // Return the updated response DTO
        return new TypeResponseDTO(updatedinvoiceType.getId(), updatedinvoiceType.getTypeName());
    }

    @Override
    public TypeResponseDTO setCategory(String categoryName) {
        // Convert categoryName to lowercase for case-insensitive comparison
        String normalizedCategoryName = categoryName.toLowerCase();

        // Check if a type with the same name already exists
        invoiceTypeRepository.findByTypeNameIgnoreCase(normalizedCategoryName)
                .ifPresent(existingCategory -> {
                    throw new RuntimeException("Type already exists with name: " + normalizedCategoryName);
                });

        // Create a new Type object
        InvoiceType invoiceType = new InvoiceType();
        invoiceType.setTypeName(categoryName);

        InvoiceType savedCategory = invoiceTypeRepository.save(invoiceType);
        return new TypeResponseDTO(savedCategory.getId(), savedCategory.getTypeName());
    }
}

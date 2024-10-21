package com.omis.workshopManagementSystemOUSL.service.category.imple;

import com.omis.workshopManagementSystemOUSL.models.category.InvoiceType;
import com.omis.workshopManagementSystemOUSL.models.category.ItemType;
import com.omis.workshopManagementSystemOUSL.payload.response.category_response.CategoryResponseDTO;
import com.omis.workshopManagementSystemOUSL.repository.category.InvoiceTypeRepository;
import com.omis.workshopManagementSystemOUSL.service.category.InvoiceTypeService;
import com.omis.workshopManagementSystemOUSL.utils.exeption_handler.exceptions.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class InvoiceTypeServiceImple implements InvoiceTypeService {
    @Autowired
    private InvoiceTypeRepository invoiceTypeRepository;

    @Override
    public List<CategoryResponseDTO> getAllCategories() {
        // Fetch all item invoiceTypes where isDeleted is false
        List<InvoiceType> invoiceTypes = invoiceTypeRepository.findByIsDeletedFalse();

        // Convert to a list of CategoryResponseDTO
        return invoiceTypes.stream()
                .map(invoiceType -> new CategoryResponseDTO(invoiceType.getId(), invoiceType.getCategoryName()))
                .collect(Collectors.toList());
    }

    public CategoryResponseDTO deleteCategory(Long itemId) {
        // Find the item by ID, throw exception if not found
        InvoiceType invoiceType = invoiceTypeRepository.findById(itemId)
                .orElseThrow(() -> new ResourceNotFoundException("Item type not found"));
        // Delete the item type from the repository
        invoiceType.setIsDeleted(true);
        // Save the updated invoiceType back to the repository
        InvoiceType updatedInvoiceType = invoiceTypeRepository.save(invoiceType);
        // Return the response DTO containing details of the deleted item
        return new CategoryResponseDTO(updatedInvoiceType.getId(), updatedInvoiceType.getCategoryName());
    }

    @Override
    public CategoryResponseDTO editCategory(Long id, String newCategoryName) {
        // Convert categoryName to lowercase for case-insensitive comparison
        String normalizedNewCategoryName = newCategoryName.toLowerCase();
        // Check if a category with the same name already exists
        invoiceTypeRepository.findByCategoryNameIgnoreCase(normalizedNewCategoryName)
                .ifPresent(existingCategory -> {
                    throw new IllegalArgumentException("Category already exists with name: " + normalizedNewCategoryName);
                });
        // Find the existing category by its id
        InvoiceType invoiceType = invoiceTypeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found"));
        // Update the categoryName
        invoiceType.setCategoryName(newCategoryName);
        // Save the updated invoiceType back to the repository
        InvoiceType updatedinvoiceType = invoiceTypeRepository.save(invoiceType);
        // Return the updated response DTO
        return new CategoryResponseDTO(updatedinvoiceType.getId(), updatedinvoiceType.getCategoryName());
    }

    @Override
    public CategoryResponseDTO setCategory(String categoryName) {
        // Convert categoryName to lowercase for case-insensitive comparison
        String normalizedCategoryName = categoryName.toLowerCase();

        // Check if a category with the same name already exists
        invoiceTypeRepository.findByCategoryNameIgnoreCase(normalizedCategoryName)
                .ifPresent(existingCategory -> {
                    throw new IllegalArgumentException("Category already exists with name: " + normalizedCategoryName);
                });

        // Create a new Category object
        InvoiceType invoiceType = new InvoiceType();
        invoiceType.setCategoryName(categoryName);

        InvoiceType savedCategory = invoiceTypeRepository.save(invoiceType);
        return new CategoryResponseDTO(savedCategory.getId(), savedCategory.getCategoryName());
    }
}

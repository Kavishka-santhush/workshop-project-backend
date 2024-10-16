package com.omis.workshopManagementSystemOUSL.service.category.imple;

import com.omis.workshopManagementSystemOUSL.models.category.Category;
import com.omis.workshopManagementSystemOUSL.models.category.ItemType;
import com.omis.workshopManagementSystemOUSL.payload.response.category_response.CategoryResponseDTO;
import com.omis.workshopManagementSystemOUSL.repository.ItemTypeRepository;
import com.omis.workshopManagementSystemOUSL.service.category.ItemTypeService;
import com.omis.workshopManagementSystemOUSL.utils.exeption_handler.ResourceNotFoundException;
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
        // Fetch all item subtypes
        List<ItemType> itemTypes = itemTypeRepository.findAll();

        // Convert to a list of CategoryResponseDTO
        return itemTypes.stream()
                .map(itemType -> new CategoryResponseDTO(itemType.getId(), itemType.getCategoryName()))
                .collect(Collectors.toList());
    }

    @Override
    public CategoryResponseDTO setCategory(String categoryName) {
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
}

package com.omis.workshopManagementSystemOUSL.service.category.impl;

import com.omis.workshopManagementSystemOUSL.models.category.ItemSubType;
import com.omis.workshopManagementSystemOUSL.models.category.ItemType;
import com.omis.workshopManagementSystemOUSL.payload.response.CategoryResponseDTO;
import com.omis.workshopManagementSystemOUSL.repository.ItemTypeRepository;
import com.omis.workshopManagementSystemOUSL.service.category.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ItemTypeServiceImple implements CategoryService<ItemType> {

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
}

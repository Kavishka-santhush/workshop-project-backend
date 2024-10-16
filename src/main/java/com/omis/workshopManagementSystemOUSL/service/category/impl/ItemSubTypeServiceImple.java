package com.omis.workshopManagementSystemOUSL.service.category.impl;

import com.omis.workshopManagementSystemOUSL.models.category.ItemSubType;
import com.omis.workshopManagementSystemOUSL.payload.response.CategoryResponseDTO;
import com.omis.workshopManagementSystemOUSL.repository.ItemSubTypeRepository;
import com.omis.workshopManagementSystemOUSL.service.category.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ItemSubTypeServiceImple implements CategoryService<ItemSubType> {

    @Autowired
    private ItemSubTypeRepository itemSubTypeRepository;

    @Override
    public List<CategoryResponseDTO> getAllCategories() {
        // Fetch all item subtypes
        List<ItemSubType> itemSubTypes = itemSubTypeRepository.findAll();

        // Convert to a list of CategoryResponseDTO
        return itemSubTypes.stream()
                .map(itemSubType -> new CategoryResponseDTO(itemSubType.getId(), itemSubType.getCategoryName()))
                .collect(Collectors.toList());
    }
}

package com.omis.workshopManagementSystemOUSL.service.category.impl;

import com.omis.workshopManagementSystemOUSL.models.category.ItemType;
import com.omis.workshopManagementSystemOUSL.repository.ItemTypeRepository;
import com.omis.workshopManagementSystemOUSL.service.category.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ItemTypeServiceImple implements CategoryService<ItemType> {

    @Autowired
    private ItemTypeRepository itemTypeRepository;

    @Override
    public List<ItemType> getAllCategories() {
        return itemTypeRepository.findAll();
    }
}

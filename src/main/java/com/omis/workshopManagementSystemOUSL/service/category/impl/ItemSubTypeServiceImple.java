package com.omis.workshopManagementSystemOUSL.service.category.impl;

import com.omis.workshopManagementSystemOUSL.models.category.ItemSubType;
import com.omis.workshopManagementSystemOUSL.repository.ItemSubTypeRepository;
import com.omis.workshopManagementSystemOUSL.service.category.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ItemSubTypeServiceImple implements CategoryService<ItemSubType> {

    @Autowired
    private ItemSubTypeRepository itemSubTypeRepository;

    @Override
    public List<ItemSubType> getAllCategories() {
        return itemSubTypeRepository.findAll();
    }
}

package com.omis.workshopManagementSystemOUSL.service.category;

import com.omis.workshopManagementSystemOUSL.models.category.Category;

import java.util.List;

public interface CategoryService<T extends Category> {
    List<T> getAllCategories();
}

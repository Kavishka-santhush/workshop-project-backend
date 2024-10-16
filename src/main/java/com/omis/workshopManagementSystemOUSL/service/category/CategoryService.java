package com.omis.workshopManagementSystemOUSL.service.category;

import com.omis.workshopManagementSystemOUSL.models.category.Category;
import com.omis.workshopManagementSystemOUSL.payload.response.category_response.CategoryResponseDTO;

import java.util.List;

public interface CategoryService<T extends Category> {
    List<CategoryResponseDTO> getAllCategories();
    CategoryResponseDTO editCategory(Long id, String newCategoryName);
    CategoryResponseDTO deleteCategory(Long itemId);
}

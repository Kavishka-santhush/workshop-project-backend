package com.omis.workshopManagementSystemOUSL.service.category;

import com.omis.workshopManagementSystemOUSL.models.category.ItemType;
import com.omis.workshopManagementSystemOUSL.payload.response.category_response.CategoryResponseDTO;

public interface ItemTypeService extends CategoryService<ItemType>{
    CategoryResponseDTO setCategory(String categoryName);
    ItemType getCategory(Long id);
}

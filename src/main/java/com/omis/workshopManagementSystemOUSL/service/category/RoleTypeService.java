package com.omis.workshopManagementSystemOUSL.service.category;

import com.omis.workshopManagementSystemOUSL.models.category.RoleType;
import com.omis.workshopManagementSystemOUSL.payload.response.category_response.CategoryResponseDTO;

public interface RoleTypeService extends CategoryService<RoleType>{
    CategoryResponseDTO setCategory(String categoryName);
}

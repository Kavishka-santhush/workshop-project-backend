package com.omis.workshopManagementSystemOUSL.service.category;

import com.omis.workshopManagementSystemOUSL.models.category.ItemSubType;
import com.omis.workshopManagementSystemOUSL.models.category.ItemType;
import com.omis.workshopManagementSystemOUSL.payload.request.category_request.ItemSubTypeRequestDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.category_response.CategoryResponseDTO;

import java.util.List;

public interface ItemSubTypeService extends CategoryService<ItemSubType> {
    List<CategoryResponseDTO> getItemSubTypes(Long id);
    CategoryResponseDTO setCategory(Long itemTypeId, String categoryName);
}

package com.omis.workshopManagementSystemOUSL.service.type;

import com.omis.workshopManagementSystemOUSL.models.type.Type;
import com.omis.workshopManagementSystemOUSL.payload.response.type_response.TypeResponseDTO;

import java.util.List;

public interface TypeService<T extends Type> {
    List<TypeResponseDTO> getAllCategories();
    TypeResponseDTO editCategory(Long id, String newCategoryName);
    TypeResponseDTO deleteCategory(Long itemId);
}

package com.omis.workshopManagementSystemOUSL.service.type;

import com.omis.workshopManagementSystemOUSL.models.type.ItemType;
import com.omis.workshopManagementSystemOUSL.payload.response.type_response.TypeResponseDTO;

public interface ItemTypeService extends TypeService<ItemType> {
    TypeResponseDTO setCategory(String categoryName);
    ItemType getCategory(Long id);
}

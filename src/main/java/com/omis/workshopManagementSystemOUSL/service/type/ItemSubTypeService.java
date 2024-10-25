package com.omis.workshopManagementSystemOUSL.service.type;

import com.omis.workshopManagementSystemOUSL.models.type.ItemSubType;
import com.omis.workshopManagementSystemOUSL.payload.response.type_response.TypeResponseDTO;

import java.util.List;

public interface ItemSubTypeService extends TypeService<ItemSubType> {
    List<TypeResponseDTO> getItemSubTypes(Long id);
    TypeResponseDTO setCategory(Long itemTypeId, String categoryName);
}

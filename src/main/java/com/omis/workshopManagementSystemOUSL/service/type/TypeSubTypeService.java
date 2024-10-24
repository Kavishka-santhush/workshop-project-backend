package com.omis.workshopManagementSystemOUSL.service.type;

import com.omis.workshopManagementSystemOUSL.models.type.TypeSubType;
import com.omis.workshopManagementSystemOUSL.payload.response.type_response.TypeResponseDTO;

import java.util.List;

public interface TypeSubTypeService extends TypeService<TypeSubType> {
    List<TypeResponseDTO> getItemSubTypes(Long id);
    TypeResponseDTO setCategory(Long itemTypeId, String categoryName);
}

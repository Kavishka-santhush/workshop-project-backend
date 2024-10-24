package com.omis.workshopManagementSystemOUSL.service.type;

import com.omis.workshopManagementSystemOUSL.models.type.TypeType;
import com.omis.workshopManagementSystemOUSL.payload.response.type_response.TypeResponseDTO;

public interface TypeTypeService extends TypeService<TypeType> {
    TypeResponseDTO setCategory(String categoryName);
    TypeType getCategory(Long id);
}

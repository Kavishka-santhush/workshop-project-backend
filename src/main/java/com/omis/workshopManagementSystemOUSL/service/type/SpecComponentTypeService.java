package com.omis.workshopManagementSystemOUSL.service.type;

import com.omis.workshopManagementSystemOUSL.models.type.SpecComponentType;
import com.omis.workshopManagementSystemOUSL.payload.response.type_response.TypeResponseDTO;

public interface SpecComponentTypeService extends TypeService<SpecComponentType> {
    TypeResponseDTO setCategory(String categoryName);
    SpecComponentType getCategory(Long specComponentTypeId);
}

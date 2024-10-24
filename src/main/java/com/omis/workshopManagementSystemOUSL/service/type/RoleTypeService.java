package com.omis.workshopManagementSystemOUSL.service.type;

import com.omis.workshopManagementSystemOUSL.models.type.RoleType;
import com.omis.workshopManagementSystemOUSL.payload.response.type_response.TypeResponseDTO;

public interface RoleTypeService extends TypeService<RoleType> {
    TypeResponseDTO setCategory(String categoryName);
}

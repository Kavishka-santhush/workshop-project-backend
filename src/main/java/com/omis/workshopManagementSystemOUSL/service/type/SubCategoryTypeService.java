package com.omis.workshopManagementSystemOUSL.service.type;

import com.omis.workshopManagementSystemOUSL.models.type.SubCategoryType;
import com.omis.workshopManagementSystemOUSL.payload.response.type_response.TypeResponseDTO;

import java.util.List;

public interface SubCategoryTypeService extends TypeService<SubCategoryType> {
    List<TypeResponseDTO> getSubCategoryTypes(Long id);
    TypeResponseDTO setCategory(Long specComponentTypeId, String categoryName);
    List<TypeResponseDTO> findCategoryByName(Long specComponentTypeId, String userinput);
}

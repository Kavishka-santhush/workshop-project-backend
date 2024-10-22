package com.omis.workshopManagementSystemOUSL.service.category;

import com.omis.workshopManagementSystemOUSL.models.category.SpecComponentType;
import com.omis.workshopManagementSystemOUSL.payload.response.category_response.CategoryResponseDTO;

import java.util.List;

public interface SpecComponentTypeService extends CategoryService<SpecComponentType> {
    CategoryResponseDTO setCategory(String categoryName);
    List<SpecComponentType> getSpecComponentTypesForItemSubType(Long itemSubTypeId);
    void removeAllSpecComponentTypesFromItemSubType(Long itemSubTypeId);
    void removeSpecComponentTypesFromItemSubType(Long itemSubTypeId, List<Long> specComponentTypeIds);
    void addSpecComponentTypesToItemSubType(Long itemSubTypeId, List<Long> specComponentTypeIds);

}

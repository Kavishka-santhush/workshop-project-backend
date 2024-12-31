package com.omis.workshopManagementSystemOUSL.service.type;

import com.omis.workshopManagementSystemOUSL.models.type.SpecComponentType;
import com.omis.workshopManagementSystemOUSL.payload.response.type_response.SpecTemplateResponse;
import com.omis.workshopManagementSystemOUSL.payload.response.type_response.TypeResponseDTO;

import java.util.List;

public interface SpecTemplateService extends TypeService<SpecComponentType> {
    List<TypeResponseDTO> getSpecComponentTypesForItemSubType(Long itemSubTypeId);
    void removeAllSpecComponentTypesFromItemSubType(Long itemSubTypeId);
    void removeSpecComponentTypesFromItemSubType(Long itemSubTypeId, List<Long> specComponentTypeIds);
    void addSpecComponentTypesToItemSubType(Long itemSubTypeId, List<Long> specComponentTypeIds);

    SpecTemplateResponse getSpecTemplateForItemSubType(Long itemSubTypeId);
}

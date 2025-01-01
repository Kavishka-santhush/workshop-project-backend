package com.omis.workshopManagementSystemOUSL.service.type;

import com.omis.workshopManagementSystemOUSL.models.type.SpecComponentType;
import com.omis.workshopManagementSystemOUSL.payload.request.type_request.SpecTemplateRequestDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.type_response.SpecTemplateResponseDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.type_response.TypeResponseDTO;

import java.util.List;

public interface SpecTemplateService extends TypeService<SpecComponentType> {
    List<TypeResponseDTO> getSpecComponentTypesForItemSubType(Long itemSubTypeId);
    void removeAllSpecComponentTypesFromItemSubType(Long itemSubTypeId);
    void removeSpecComponentTypesFromItemSubType(Long itemSubTypeId, List<Long> specComponentTypeIds);
    void addSpecComponentTypesToItemSubType(Long itemSubTypeId, List<Long> specComponentTypeIds);

    SpecTemplateResponseDTO getSpecTemplateForItemSubType(Long itemSubTypeId);

    SpecTemplateResponseDTO setSpecTemplateForItemSubType(SpecTemplateRequestDTO specTemplateRequestDTO);

}

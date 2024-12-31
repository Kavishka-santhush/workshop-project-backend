package com.omis.workshopManagementSystemOUSL.service.type;

import com.omis.workshopManagementSystemOUSL.models.type.ItemSubType;
import com.omis.workshopManagementSystemOUSL.payload.response.type_response.SubTypeResponseDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.type_response.TypeResponseDTO;

import java.util.List;

public interface ItemSubTypeService extends TypeService<ItemSubType> {
    List<SubTypeResponseDTO> getItemSubTypes(Long id);
    TypeResponseDTO setCategory(Long itemTypeId, String categoryName);
    TypeResponseDTO setItemSubTypeNamingLogic(Long item_sub_type_id, List<Integer> componentList);
}

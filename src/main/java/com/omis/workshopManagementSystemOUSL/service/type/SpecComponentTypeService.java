package com.omis.workshopManagementSystemOUSL.service.type;

import com.omis.workshopManagementSystemOUSL.models.type.SpecComponentType;
import com.omis.workshopManagementSystemOUSL.payload.response.type_response.TypeResponseDTO;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface SpecComponentTypeService extends TypeService<SpecComponentType> {
    TypeResponseDTO setCategory(String categoryName);
    SpecComponentType getCategory(Long specComponentTypeId);

     List<Long> getSpecComponentTypeIdsByItemSubTypeId(Long itemSubTypeId);

}

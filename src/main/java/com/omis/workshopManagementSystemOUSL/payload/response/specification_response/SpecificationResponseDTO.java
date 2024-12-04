package com.omis.workshopManagementSystemOUSL.payload.response.specification_response;


import com.omis.workshopManagementSystemOUSL.models.type.SpecComponentType;
import com.omis.workshopManagementSystemOUSL.models.type.SubCategoryType;
import com.omis.workshopManagementSystemOUSL.utils.converters.ListSpecificationJsonConverter.SpecificationEntry;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class SpecificationResponseDTO {

        private Long id;
        private String itemName;
        private List<SpecificationEntryDTO> specification;
        private boolean isSerialNumberAvailable;
        private Long itemSubTypeId;

}


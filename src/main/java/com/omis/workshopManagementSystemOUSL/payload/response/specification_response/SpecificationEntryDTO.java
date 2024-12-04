package com.omis.workshopManagementSystemOUSL.payload.response.specification_response;

import com.omis.workshopManagementSystemOUSL.models.type.SpecComponentType;
import com.omis.workshopManagementSystemOUSL.models.type.SubCategoryType;
import com.omis.workshopManagementSystemOUSL.payload.response.type_response.TypeResponseDTO;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class SpecificationEntryDTO {
        private TypeResponseDTO specComponentType;
        private TypeResponseDTO subCategoryType;
}

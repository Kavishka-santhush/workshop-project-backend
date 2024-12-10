package com.omis.workshopManagementSystemOUSL.payload.request.specification_request;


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
public class SpecificationRequestDTO {

    private Long id;
    private String itemName;
    private List<SpecificationEntry> specification;
    private boolean isSerialNumberAvailable;
    private Long itemSubTypeId;

}

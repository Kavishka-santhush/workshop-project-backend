package com.omis.workshopManagementSystemOUSL.payload.request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class SparePartDTO {
    private Long jobId;
    private Long itemId;
    private String itemName;
    private Long createdBy;
}

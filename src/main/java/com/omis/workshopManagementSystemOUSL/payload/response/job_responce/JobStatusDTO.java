package com.omis.workshopManagementSystemOUSL.payload.response.job_responce;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class JobStatusDTO {
    private Long id;
    private String comment;
    private String createdOn;
    private Long createdBy;
    private String createdByName;
    private String status;
    private Long sparePartId;
}

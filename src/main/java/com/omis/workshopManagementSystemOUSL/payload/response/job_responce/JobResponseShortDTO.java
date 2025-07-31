package com.omis.workshopManagementSystemOUSL.payload.response.job_responce;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class JobResponseShortDTO {
    private Long jobId;
    private Long jobNo;
    private String ItemSerialNo;
    private String ItemName;
    private String technicianUserName;
    private Long technicianId;
    private String status;
    private String createdDate;
    private String dueDate;
    private String itemType;
    private Boolean hasCondemnRequest;
}

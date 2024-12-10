package com.omis.workshopManagementSystemOUSL.payload.response.job_responce;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class JobResponseDTO {
    private Long jobId;
    private Long jobNo;
    private String faultDescription;
    private String otherAccessories;
    private Long JobCreatedPersonId;
    private String JobCreatedPersonName;
    private String ItemName;
    private String ItemSerialNo;
}

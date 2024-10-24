package com.omis.workshopManagementSystemOUSL.payload.request.job_creation_request;

import lombok.*;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class JobCreationDTO {
    private String faultDescription;
    private Long createdPersonId;
    private String itemSerialNo;
    private Long itemOwnerId;
}
package com.omis.workshopManagementSystemOUSL.payload.response.job_responce;

import lombok.*;

import java.time.LocalDateTime;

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
    private String technicianName;
    private String status;
    private String createdDate;
    private String dueDate;
}

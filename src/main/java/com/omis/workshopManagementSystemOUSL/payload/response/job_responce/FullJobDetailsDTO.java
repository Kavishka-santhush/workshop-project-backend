package com.omis.workshopManagementSystemOUSL.payload.response.job_responce;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class FullJobDetailsDTO {
    private Long jobId;
    private Long jobNo;
    private String createdBy;
    private String ItemSerialNo;
    private String ItemName;
    private String technicianUserName;
    private Long technicianId;
    private String createdDate;
    private String currentStatus;
    private String dueDate;
    private String warrantyStatus;
    private String supplierName;
    private String supplierAddress;
    private String supplierPhone;
    private String supplierEmail;
    private String technicianStatus;
    private String fault;
}
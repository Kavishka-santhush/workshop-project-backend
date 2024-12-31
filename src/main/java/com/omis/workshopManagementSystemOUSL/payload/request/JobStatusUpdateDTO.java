package com.omis.workshopManagementSystemOUSL.payload.request;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class JobStatusUpdateDTO {
    private Long jobId;
    private int statusId;
}

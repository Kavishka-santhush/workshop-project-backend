package com.omis.workshopManagementSystemOUSL.payload.request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CommentDTO {
    private Long jobId;
    private String comment;
    private Long createdBy;
    private Long sparePartId;
}
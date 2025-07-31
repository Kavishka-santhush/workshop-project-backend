package com.omis.workshopManagementSystemOUSL.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CondemnationRequestDTO {
    private Long id;
    private String message;
    private Boolean approved;
    private Long requestedById;
    private String requestedByName;
}

package com.omis.workshopManagementSystemOUSL.payload.request.technician_request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TechnicianDTO {
    private int id;
    private String userName;
    private String fullName;
    private String email;
    private int roleId;

}

package com.omis.userManagementService.payload.response;

import lombok.Data;

@Data
public class PermissionDTO {
    private String routeLink;
    private Boolean view;
    private Boolean edit;
    private Boolean add;
    private Boolean delete;
}

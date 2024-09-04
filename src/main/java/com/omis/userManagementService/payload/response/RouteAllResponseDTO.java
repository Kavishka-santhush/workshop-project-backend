package com.omis.userManagementService.payload.response;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.omis.userManagementService.models.Category;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class RouteAllResponseDTO {

    private Long id;

    private String label;

    private String labelName;

    private String routeLink;

    private Long categoryId;

    private String categoryName;

    private Boolean active = false;

    private Boolean isParent = false;

    private Long parentId;
}

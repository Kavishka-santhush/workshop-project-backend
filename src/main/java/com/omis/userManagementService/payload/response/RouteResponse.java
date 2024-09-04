package com.omis.userManagementService.payload.response;

import com.omis.userManagementService.models.Category;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RouteResponse {
    private Long id;
    private String label;
    private Long categoryId;
    private String categoryName;
}

package com.omis.workshopManagementSystemOUSL.payload.response.type_response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class SpecTemplateResponseDTO {

    private Long item_sub_type_id;

    private List<Integer> naming_order;

    private List<Long> spec_components;

}





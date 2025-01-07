package com.omis.workshopManagementSystemOUSL.payload.request.type_request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;



@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class SpecTemplateRequestDTO {


    private Long item_sub_type_id;

    private List<Integer> naming_order;

    private List<Long> spec_components;
}

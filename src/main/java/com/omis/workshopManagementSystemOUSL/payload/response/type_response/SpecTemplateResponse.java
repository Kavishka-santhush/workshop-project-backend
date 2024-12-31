package com.omis.workshopManagementSystemOUSL.payload.response.type_response;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.lang.reflect.Array;
import java.util.List;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class SpecTemplateResponse {

    private Long item_sub_type_id;

    private List<Integer> naming_order;

    private List<Integer> spec_components;

}





package com.omis.workshopManagementSystemOUSL.payload.request.specification_request;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class SpecificationRequestDTO {

    private Long id;
    private String itemname;
    private String specification;
    private boolean isserialnumberavailable;
    private Long itemsubtypeid;

}

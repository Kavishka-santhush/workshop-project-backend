package com.omis.workshopManagementSystemOUSL.payload.response.specification_response;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor

public class SpecificationResponseDTO {

        private Long id;
        private String itemname;
        private String specification;
        private boolean isserialnumberavailable;
        private Long itemsubtypeid;

}

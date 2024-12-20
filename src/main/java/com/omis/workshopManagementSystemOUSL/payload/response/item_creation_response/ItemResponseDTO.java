package com.omis.workshopManagementSystemOUSL.payload.response.item_creation_response;


import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
public class ItemResponseDTO {

    private Long itemId;
    private String serialNo;
    private Boolean status;
    private Long specificationId;
    private Long invoiceItemId;

}








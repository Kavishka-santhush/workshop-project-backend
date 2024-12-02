package com.omis.workshopManagementSystemOUSL.payload.response.item_creation_response;


import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
public class ItemResponseDTO {

    private Long itemId;
    private String itemName;
    private String serialNo;
    private Long specificationId;
    private Long invoiceItemId;

}








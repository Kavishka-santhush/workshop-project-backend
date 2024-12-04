package com.omis.workshopManagementSystemOUSL.payload.request.item_creation_request;

import com.omis.workshopManagementSystemOUSL.models.specification.Specification;
import jakarta.persistence.*;
import lombok.*;


@Setter
@Getter
@NoArgsConstructor
public class ItemRequestDTO {

    private Long itemId;
    private String itemName;
    private String serialNo;
    private Long specificationId;
    private Long invoiceItemId;

}








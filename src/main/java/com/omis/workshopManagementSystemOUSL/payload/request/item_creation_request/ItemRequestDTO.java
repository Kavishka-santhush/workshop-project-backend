package com.omis.workshopManagementSystemOUSL.payload.request.item_creation_request;

import com.omis.workshopManagementSystemOUSL.models.specification.Specification;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;


@Setter
@Getter
@NoArgsConstructor
public class ItemRequestDTO {

    private Long itemId;
    private List<String> serialNo;
    private Long specificationId;
    private Long invoiceItemId;

}








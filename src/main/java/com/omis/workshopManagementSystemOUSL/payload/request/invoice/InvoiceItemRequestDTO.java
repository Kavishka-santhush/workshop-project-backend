package com.omis.workshopManagementSystemOUSL.payload.request.invoice;

import com.omis.workshopManagementSystemOUSL.models.invoice.Invoice;
import lombok.*;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class InvoiceItemRequestDTO {

    private Long id;
    private Long invoiceId;
    private Long specificationId;
    private String itemDescription;
    private int quantity;
    private double unitPrice;
    private int warrentyPeriod;


}

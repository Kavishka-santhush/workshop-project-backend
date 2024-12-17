package com.omis.workshopManagementSystemOUSL.payload.request.invoice;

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
    private int quantity;
    private double unitPrice;
    private int warrantyPeriod;


}

package com.omis.workshopManagementSystemOUSL.payload.request.invoice;

import lombok.*;

import java.util.List;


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
    private List<String> serialNumbers;
}

package com.omis.workshopManagementSystemOUSL.payload.response.invoice;

import lombok.*;

import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class InvoiceResponseDTO {


    private Long invoiceId;
    private Date invoiceDate;
    private String purchaseOrderNo;
    private Long supplierId;
    private Long invoiceTypeId;

}

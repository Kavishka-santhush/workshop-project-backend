package com.omis.workshopManagementSystemOUSL.payload.request.invoice;

import lombok.*;

import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class InvoiceRequestDTO {


    private Long invoiceId;
    private String invoiceDate;
    private String purchaseOrderNo;
    private Long supplierId;
    private Long invoiceTypeId;

}

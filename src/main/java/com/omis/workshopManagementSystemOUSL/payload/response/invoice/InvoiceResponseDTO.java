package com.omis.workshopManagementSystemOUSL.payload.response.invoice;

import com.omis.workshopManagementSystemOUSL.payload.response.supplier_response.SupplierResponseDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.type_response.TypeResponseDTO;
import lombok.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class InvoiceResponseDTO {
    private Long invoiceId;
    private String invoiceNumber;
    private LocalDate invoiceDate;
    private String purchaseOrderNo;
    private SupplierResponseDTO supplier;
    private TypeResponseDTO invoiceType;
    private List<InvoiceItemResponseDTO> invoiceItems= new ArrayList<>();
}

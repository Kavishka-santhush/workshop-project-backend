package com.omis.workshopManagementSystemOUSL.payload.response.invoice;

//import com.omis.workshopManagementSystemOUSL.models.invoice.InvoiceItemId;
import com.omis.workshopManagementSystemOUSL.models.invoice.Invoice;
import com.omis.workshopManagementSystemOUSL.payload.response.item_creation_response.ItemResponseDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.specification_response.SpecificationResponseDTO;
import lombok.*;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class InvoiceItemResponseDTO {
    private Long id;
    private long invoiceId;
    private SpecificationResponseDTO specification;
    private int quantity;
    private double unitPrice;
    private int warrantyPeriod;
    private List<ItemResponseDTO> serialNumbers;
}



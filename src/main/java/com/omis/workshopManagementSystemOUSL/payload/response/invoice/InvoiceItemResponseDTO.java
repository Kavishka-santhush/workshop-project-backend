package com.omis.workshopManagementSystemOUSL.payload.response.invoice;

//import com.omis.workshopManagementSystemOUSL.models.invoice.InvoiceItemId;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class InvoiceItemResponseDTO {

    private Long id;
    private Long invoiceId;
    private Long specificationId;
    private String itemDescription;
    private int quantity;
    private double unitPrice;
    private int warrentyPeriod;

}



package com.omis.workshopManagementSystemOUSL.models.invoice;

import com.omis.workshopManagementSystemOUSL.models.specification.Specification;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class InvoiceItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // Composite key (invoiceId + invoiceItemId)

    @ManyToOne
    @JoinColumn(name = "invoice_id", nullable = false)
    private Invoice invoice;


    @NonNull
    @ManyToOne
    @JoinColumn(name = "specification_id")
    private Specification specification;

    @Column(name = "itemDescription")
    private String itemDescription;

    @Column(name = "quantity")
    private int quantity;

    @Column(name = "unitPrice")
    private double unitPrice;

    @Column(name = "warrentyPeriod")
    private int warrentyPeriod;


}

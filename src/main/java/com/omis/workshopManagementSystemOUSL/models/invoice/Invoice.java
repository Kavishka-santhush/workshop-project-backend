package com.omis.workshopManagementSystemOUSL.models.invoice;

import com.omis.workshopManagementSystemOUSL.models.specification.Specification;
import com.omis.workshopManagementSystemOUSL.models.supplier.Supplier;
import com.omis.workshopManagementSystemOUSL.models.type.InvoiceType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Invoice {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long invoiceId;

    @Column(name = "invoiceDate")
    private Date invoiceDate;

    @Column(name = "PurchaseOrderNo", unique = true) // Ensure serial number is unique
    private String purchaseOrderNo;

    @NonNull
    @ManyToOne
    @JoinColumn(name = "supplier_id")
    private Supplier supplier;

    @NonNull
    @ManyToOne
    @JoinColumn(name = "invoice_type")
    private InvoiceType invoiceType;


}

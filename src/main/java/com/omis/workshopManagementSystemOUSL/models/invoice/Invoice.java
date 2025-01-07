package com.omis.workshopManagementSystemOUSL.models.invoice;

import com.omis.workshopManagementSystemOUSL.models.auditor_entity.AuditorEntity;
import com.omis.workshopManagementSystemOUSL.models.specification.Specification;
import com.omis.workshopManagementSystemOUSL.models.supplier.Supplier;
import com.omis.workshopManagementSystemOUSL.models.type.InvoiceType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Invoice extends AuditorEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "invoice_id")
    private Long invoiceId;

    @Column(name = "invoice_number")
    private String invoiceNumber;

    @Column(name = "invoice_date")
    private LocalDate invoiceDate;

    @Column(name = "purchase_order_no", unique = true)
    private String purchaseOrderNo;

    @NonNull
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "supplier_id")
    private Supplier supplier;

    @NonNull
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "invoice_type")
    private InvoiceType invoiceType;


}

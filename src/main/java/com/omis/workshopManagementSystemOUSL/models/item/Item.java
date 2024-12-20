package com.omis.workshopManagementSystemOUSL.models.item;

import com.omis.workshopManagementSystemOUSL.models.auditor_entity.AuditorEntity;
import com.omis.workshopManagementSystemOUSL.models.invoice.InvoiceItem;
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
@Table(name = "items")
public class Item extends AuditorEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "item_id")
    private Long itemId;

    @Column(name = "serial_no", unique = true) // Ensure serial number is unique
    private String serialNo;

    @Column(name = "status")
    private Boolean status = false;

    @NonNull
    @ManyToOne
    @JoinColumn(name = "specification_id")
    private Specification specification;

    @NonNull
    @ManyToOne
    @JoinColumn(name = "invoice_item_id")
    private InvoiceItem invoiceItem;


}

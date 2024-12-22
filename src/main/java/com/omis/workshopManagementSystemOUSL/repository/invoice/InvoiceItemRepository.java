package com.omis.workshopManagementSystemOUSL.repository.invoice;

import com.omis.workshopManagementSystemOUSL.models.invoice.Invoice;
import com.omis.workshopManagementSystemOUSL.models.invoice.InvoiceItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface InvoiceItemRepository extends JpaRepository<InvoiceItem, Long> {
    List<InvoiceItem> findAllByInvoiceAndIsDeletedFalse(Invoice invoiceId);
}

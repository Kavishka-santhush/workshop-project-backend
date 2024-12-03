package com.omis.workshopManagementSystemOUSL.repository.invoice;

import com.omis.workshopManagementSystemOUSL.models.invoice.InvoiceItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InvoiceItemRepository extends JpaRepository<InvoiceItem, Long> {
}

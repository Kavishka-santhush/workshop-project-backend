package com.omis.workshopManagementSystemOUSL.repository.invoice;

import com.omis.workshopManagementSystemOUSL.models.invoice.Invoice;
import com.omis.workshopManagementSystemOUSL.models.specification.Specification;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;


@Repository
public interface InvoiceRepository extends JpaRepository<Invoice, Long> {
    Page<Invoice> findAllByIsDeletedFalse(Pageable pageable);

    Page<Invoice> findByInvoiceNumberIgnoreCaseContainingOrPurchaseOrderNoIgnoreCaseContainingOrInvoiceDateAndIsDeletedFalse(String userInput, String userInput1, LocalDate invoiceDate, Pageable pageable);
}

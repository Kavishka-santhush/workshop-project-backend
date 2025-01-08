package com.omis.workshopManagementSystemOUSL.service.invoice;


import com.omis.workshopManagementSystemOUSL.models.invoice.Invoice;
import com.omis.workshopManagementSystemOUSL.payload.request.invoice.InvoiceRequestDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.invoice.InvoiceResponseDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface InvoiceService  {


    InvoiceResponseDTO getInvoiceById(Long id);
    InvoiceResponseDTO updateInvoice(InvoiceRequestDTO invoiceRequestDTO);
    InvoiceResponseDTO saveInvoice(InvoiceRequestDTO invoiceRequestDTO);
    Page<InvoiceResponseDTO> getAllInvoiceData(Pageable pageable);
    Page<InvoiceResponseDTO> findInvoice(String userInput, Pageable pageable);

//    public ResponseEntity<Invoice> saveInvoice(Invoice invoice);
//    ResponseEntity<InvoiceResponseDTO> updateInvoice(InvoiceRequestDTO invoiceRequestDTO);
//    ResponseEntity<InvoiceResponseDTO> deleteInvoice(Long id);


}

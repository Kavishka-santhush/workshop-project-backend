package com.omis.workshopManagementSystemOUSL.service.invoice;


import com.omis.workshopManagementSystemOUSL.models.invoice.Invoice;
import com.omis.workshopManagementSystemOUSL.payload.request.invoice.InvoiceRequestDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.invoice.InvoiceResponseDTO;
import org.springframework.http.ResponseEntity;

public interface InvoiceService  {


//    ResponseEntity<InvoiceResponseDTO> getInvoiceById(Long id);
    ResponseEntity<InvoiceResponseDTO> saveInvoice(InvoiceRequestDTO invoiceRequestDTO);

//    public ResponseEntity<Invoice> saveInvoice(Invoice invoice);
//    ResponseEntity<InvoiceResponseDTO> updateInvoice(InvoiceRequestDTO invoiceRequestDTO);
//    ResponseEntity<InvoiceResponseDTO> deleteInvoice(Long id);


}

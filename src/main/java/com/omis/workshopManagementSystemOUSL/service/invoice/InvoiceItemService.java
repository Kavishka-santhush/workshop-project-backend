package com.omis.workshopManagementSystemOUSL.service.invoice;

import com.omis.workshopManagementSystemOUSL.payload.request.invoice.InvoiceItemRequestDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.invoice.InvoiceItemResponseDTO;

import java.util.List;

public interface InvoiceItemService {


    InvoiceItemResponseDTO saveInvoiceItem(InvoiceItemRequestDTO invoiceItemRequestDTO);
    List<InvoiceItemResponseDTO> updateInvoiceItems(List<InvoiceItemRequestDTO> invoiceItemRequestDTO);
    List<InvoiceItemResponseDTO> getAllInvoiceItems(Long invoiceId);
    List<InvoiceItemResponseDTO> saveInvoiceItems(List<InvoiceItemRequestDTO> invoiceItemRequestDTOList);
    InvoiceItemResponseDTO deleteInvoiceItem(Long invoiceItemId);


}

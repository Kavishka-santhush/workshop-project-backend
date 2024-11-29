package com.omis.workshopManagementSystemOUSL.service.invoice.impl;


import com.omis.workshopManagementSystemOUSL.models.invoice.Invoice;
import com.omis.workshopManagementSystemOUSL.payload.request.invoice.InvoiceRequestDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.invoice.InvoiceResponseDTO;
import com.omis.workshopManagementSystemOUSL.repository.invoice.InvoiceRepository;
import com.omis.workshopManagementSystemOUSL.service.invoice.InvoiceService;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class InvoiceServiceImpl implements InvoiceService {

    @Autowired
    private InvoiceRepository invoiceRepository;

    @Autowired
    ModelMapper modelMapper;

    @Override
    public ResponseEntity<InvoiceResponseDTO> saveInvoice(InvoiceRequestDTO invoiceRequestDTO) {


        Invoice invoice = modelMapper.map(invoiceRequestDTO, Invoice.class);
        invoiceRepository.save(invoice);
        InvoiceResponseDTO invoiceResponseDTO = modelMapper.map(invoice, InvoiceResponseDTO.class);
        return ResponseEntity.ok(invoiceResponseDTO);




    }


//    @Override - working without DTO
//    public ResponseEntity<Invoice> saveInvoice(Invoice invoice) {
//        invoiceRepository.save(invoice);
//        return ResponseEntity.ok(invoice);
//    }






}

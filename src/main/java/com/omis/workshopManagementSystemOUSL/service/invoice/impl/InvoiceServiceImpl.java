package com.omis.workshopManagementSystemOUSL.service.invoice.impl;


import com.omis.workshopManagementSystemOUSL.models.invoice.Invoice;
import com.omis.workshopManagementSystemOUSL.models.invoice.InvoiceItem;
import com.omis.workshopManagementSystemOUSL.models.supplier.Supplier;
import com.omis.workshopManagementSystemOUSL.models.type.InvoiceType;
import com.omis.workshopManagementSystemOUSL.payload.request.invoice.InvoiceRequestDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.invoice.InvoiceItemResponseDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.invoice.InvoiceResponseDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.type_response.TypeResponseDTO;
import com.omis.workshopManagementSystemOUSL.repository.invoice.InvoiceRepository;
import com.omis.workshopManagementSystemOUSL.repository.supplier.SupplierRepository;
import com.omis.workshopManagementSystemOUSL.repository.type.InvoiceTypeRepository;
import com.omis.workshopManagementSystemOUSL.service.invoice.InvoiceItemService;
import com.omis.workshopManagementSystemOUSL.service.invoice.InvoiceService;
import com.omis.workshopManagementSystemOUSL.utils.exeption_handler.exceptions.ResourceNotFoundException;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class InvoiceServiceImpl implements InvoiceService {

    @Autowired
    ModelMapper modelMapper;
    @Autowired
    SupplierRepository supplierRepository;
    @Autowired
    InvoiceTypeRepository invoiceTypeRepository;
    @Autowired
    private InvoiceRepository invoiceRepository;
    @Autowired
    private InvoiceItemService invoiceItemService;



    @Override
    public InvoiceResponseDTO saveInvoice(InvoiceRequestDTO invoiceRequestDTO) {
        // Map InvoiceRequestDTO to Invoice using ModelMapper
        Invoice invoice = modelMapper.map(invoiceRequestDTO, Invoice.class);

        // Resolve and set the Supplier and InvoiceType entities
        invoice.setSupplier(supplierRepository.findById(invoiceRequestDTO.getSupplierId())
                .orElseThrow(() -> new RuntimeException("Supplier not found")));
        invoice.setInvoiceType(invoiceTypeRepository.findById(invoiceRequestDTO.getInvoiceTypeId())
                .orElseThrow(() -> new RuntimeException("Invoice Type not found")));

        // Save the Invoice entity
        Invoice savedInvoice = invoiceRepository.save(invoice);

        // Map the saved Invoice entity to InvoiceResponseDTO
        return modelMapper.map(savedInvoice, InvoiceResponseDTO.class);
    }

    @Override
    public InvoiceResponseDTO getInvoiceById(Long id) {

        Optional<Invoice> invoice = invoiceRepository.findById(id);

        InvoiceResponseDTO invoiceResponseDTO = null;

        if (invoice.isPresent()) {
            invoiceResponseDTO = modelMapper.map(invoice, InvoiceResponseDTO.class);

            invoiceResponseDTO.setInvoiceItems(invoiceItemService.getAllInvoiceItems(id));
            return invoiceResponseDTO;
        } else {
            return null;
        }
    }

    @Override
    public List<InvoiceResponseDTO> getAllInvoiceData() {
        // Fetch all invoices where isDeleted is false
        List<Invoice> invoices = invoiceRepository.findByIsDeletedFalse();

        // Convert to a list of InvoiceResponseDTO using ModelMapper
        return invoices.stream()
                .map(invoice -> {
                    InvoiceResponseDTO invoiceResponseDTO = modelMapper.map(invoice, InvoiceResponseDTO.class);
                    invoiceResponseDTO.setInvoiceItems(invoiceItemService.getAllInvoiceItems(invoiceResponseDTO.getInvoiceId()));
                    return invoiceResponseDTO;
                })
                .collect(Collectors.toList());
    }

    public String deleteInvoice(Long id) {
        Optional<Invoice> invoiceOptional = invoiceRepository.findById(id);
        if (invoiceOptional.isPresent()) {
            Invoice invoice = invoiceOptional.get();

            List<InvoiceItemResponseDTO> invoiceItems = invoiceItemService.getAllInvoiceItems(id);

            // Check if all serial numbers in all invoice items have status false
            boolean allItemsStatusFalse = invoiceItems
                    .stream()
                    .allMatch(invoiceItem ->
                            invoiceItem.getSerialNumbers().stream().allMatch(serialNumber -> !serialNumber.getStatus())
                    );

            if (allItemsStatusFalse) {
                // Proceed with deleting the invoice
                invoice.setIsDeleted(true);
                invoiceRepository.save(invoice);
            } else {
                throw new RuntimeException("Cannot delete invoice. Some items have already used in the invoice.");
            }
        } else {
            throw new ResourceNotFoundException("Invoice not found");
        }
        return null;
    }


}

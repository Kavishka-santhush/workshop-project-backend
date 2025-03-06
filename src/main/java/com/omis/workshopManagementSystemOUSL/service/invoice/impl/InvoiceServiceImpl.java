package com.omis.workshopManagementSystemOUSL.service.invoice.impl;


import com.omis.workshopManagementSystemOUSL.models.invoice.Invoice;
import com.omis.workshopManagementSystemOUSL.models.invoice.InvoiceItem;
import com.omis.workshopManagementSystemOUSL.models.item.Item;
import com.omis.workshopManagementSystemOUSL.models.supplier.Supplier;
import com.omis.workshopManagementSystemOUSL.models.type.InvoiceType;
import com.omis.workshopManagementSystemOUSL.payload.request.invoice.InvoiceRequestDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.invoice.InvoiceItemResponseDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.invoice.InvoiceResponseDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.item_creation_response.ItemResponseDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.supplier_response.SupplierResponseDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.type_response.TypeResponseDTO;
import com.omis.workshopManagementSystemOUSL.repository.invoice.InvoiceItemRepository;
import com.omis.workshopManagementSystemOUSL.repository.invoice.InvoiceRepository;
import com.omis.workshopManagementSystemOUSL.repository.item.ItemRepository;
import com.omis.workshopManagementSystemOUSL.repository.supplier.SupplierRepository;
import com.omis.workshopManagementSystemOUSL.repository.type.InvoiceTypeRepository;
import com.omis.workshopManagementSystemOUSL.service.invoice.InvoiceItemService;
import com.omis.workshopManagementSystemOUSL.service.invoice.InvoiceService;
import com.omis.workshopManagementSystemOUSL.utils.exeption_handler.exceptions.ResourceNotFoundException;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Comparator;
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
    @Autowired
    private InvoiceItemRepository invoiceItemRepository;
    @Autowired
    private ItemRepository itemRepository;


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
    @Transactional
    public InvoiceResponseDTO updateInvoice(InvoiceRequestDTO invoiceRequestDTO) {
        // Map InvoiceRequestDTO to Invoice using ModelMapper
        Invoice invoice = modelMapper.map(invoiceRequestDTO, Invoice.class);

        // Resolve and set the Supplier and InvoiceType entities
        invoice.setSupplier(supplierRepository.findById(invoiceRequestDTO.getSupplierId())
                .orElseThrow(() -> new RuntimeException("Supplier not found")));
        invoice.setInvoiceType(invoiceTypeRepository.findById(invoiceRequestDTO.getInvoiceTypeId())
                .orElseThrow(() -> new RuntimeException("Invoice Type not found")));

        // Save the updated Invoice entity
        Invoice updatedInvoice = invoiceRepository.save(invoice);

        // Map the updated Invoice entity to InvoiceResponseDTO
        InvoiceResponseDTO invoiceResponseDTO = modelMapper.map(updatedInvoice, InvoiceResponseDTO.class);
        invoiceResponseDTO.setInvoiceItems(invoiceItemService.getAllInvoiceItems(invoiceRequestDTO.getInvoiceId()));
        return invoiceResponseDTO;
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
    public Page<InvoiceResponseDTO> findInvoice(String userInput, Pageable pageable) {
        LocalDate invoiceDate = null;

        // Attempt to parse userInput as a date
        try {
            invoiceDate = LocalDate.parse(userInput, DateTimeFormatter.ISO_DATE); // Expecting "YYYY-MM-DD"
        } catch (DateTimeParseException e) {
            // Not a valid date, treat it as a regular string
        }

        // Fetch data from repository
        Page<Invoice> invoicesPage = invoiceRepository
                .findByInvoiceNumberIgnoreCaseContainingOrPurchaseOrderNoIgnoreCaseContainingOrInvoiceDateAndIsDeletedFalse(
                        userInput,
                        userInput,
                        invoiceDate,
                        pageable
                );

        // Convert results to DTO
        List<InvoiceResponseDTO> invoiceData = invoicesPage.stream()
                .map(invoice -> {
                    InvoiceResponseDTO invoiceResponseDTO = modelMapper.map(invoice, InvoiceResponseDTO.class);
                    invoiceResponseDTO.setInvoiceItems(invoiceItemService.getAllInvoiceItems(invoice.getInvoiceId()));
                    return invoiceResponseDTO;
                })
                .collect(Collectors.toList());

        return new PageImpl<>(invoiceData, pageable, invoicesPage.getTotalElements());
    }




    @Override
    public Page<InvoiceResponseDTO> getAllInvoiceData(Pageable pageable) {
        // Fetch paginated invoices where isDeleted is false
        Page<Invoice> invoicesPage = invoiceRepository.findAllByIsDeletedFalse(pageable);

        // Convert each Invoice to InvoiceResponseDTO and collect into a list
        List<InvoiceResponseDTO> invoiceData = invoicesPage.getContent()
                .stream()
                .map(invoice -> {
                    // Map the Invoice entity to the InvoiceResponseDTO
                    InvoiceResponseDTO invoiceResponseDTO = modelMapper.map(invoice, InvoiceResponseDTO.class);

                    // Set additional data (e.g., invoice items)
                    invoiceResponseDTO.setInvoiceItems(
                            invoiceItemService.getAllInvoiceItems(invoice.getInvoiceId())
                    );

                    return invoiceResponseDTO;
                })
                .collect(Collectors.toList());

        // Return the DTOs wrapped in a PageImpl with the same metadata as the original Page
        return new PageImpl<>(invoiceData, pageable, invoicesPage.getTotalElements());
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

                // Mark all invoice items and related items as deleted
                for (InvoiceItemResponseDTO invoiceItemDTO : invoiceItems) {
                    Optional<InvoiceItem> invoiceItem = invoiceItemRepository.findById(invoiceItemDTO.getId());
                    if (invoiceItem.isPresent()) {
                        invoiceItem.get().setIsDeleted(true);
                        invoiceItemRepository.save(invoiceItem.get());
                    }
                    for (ItemResponseDTO itemResponseDTO : invoiceItemDTO.getSerialNumbers()) {
                        Optional<Item> item = itemRepository.findById(itemResponseDTO.getItemId());
                        if (item.isPresent()) {
                            item.get().setIsDeleted(true); // Assuming there's a way to persist this change
                            itemRepository.save(item.get()); // Save updated serial number
                        }
                    }
                }

                invoiceRepository.save(invoice);
            } else {
                throw new RuntimeException("Cannot delete invoice. Some items have already been used in the invoice.");
            }
        } else {
            throw new ResourceNotFoundException("Invoice not found");
        }
        return "Invoice successfully marked as deleted";
    }



}

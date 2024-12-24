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
        // Check if the Invoice exists
        Invoice existingInvoice = invoiceRepository.findById(invoiceRequestDTO.getInvoiceId())
                .orElseThrow(() -> new RuntimeException("Invoice with ID " + invoiceRequestDTO.getInvoiceId() + " not found"));

        // Update fields from InvoiceRequestDTO
        modelMapper.map(invoiceRequestDTO, existingInvoice);

        // Resolve and set the Supplier and InvoiceType entities
        existingInvoice.setSupplier(supplierRepository.findById(invoiceRequestDTO.getSupplierId())
                .orElseThrow(() -> new RuntimeException("Supplier with ID " + invoiceRequestDTO.getSupplierId() + " not found")));
        existingInvoice.setInvoiceType(invoiceTypeRepository.findById(invoiceRequestDTO.getInvoiceTypeId())
                .orElseThrow(() -> new RuntimeException("Invoice Type with ID " + invoiceRequestDTO.getInvoiceTypeId() + " not found")));

        // Save the updated Invoice entity
        Invoice updatedInvoice = invoiceRepository.save(existingInvoice);

        // Map the updated Invoice entity to InvoiceResponseDTO
        return modelMapper.map(updatedInvoice, InvoiceResponseDTO.class);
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

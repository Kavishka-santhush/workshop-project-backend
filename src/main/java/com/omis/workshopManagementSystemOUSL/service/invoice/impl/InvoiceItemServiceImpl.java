package com.omis.workshopManagementSystemOUSL.service.invoice.impl;

import com.omis.workshopManagementSystemOUSL.models.invoice.Invoice;
import com.omis.workshopManagementSystemOUSL.models.invoice.InvoiceItem;
import com.omis.workshopManagementSystemOUSL.models.item.Item;
import com.omis.workshopManagementSystemOUSL.models.specification.Specification;
import com.omis.workshopManagementSystemOUSL.payload.request.invoice.InvoiceItemRequestDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.invoice.InvoiceItemResponseDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.item_creation_response.ItemResponseDTO;
import com.omis.workshopManagementSystemOUSL.repository.invoice.InvoiceItemRepository;
import com.omis.workshopManagementSystemOUSL.repository.invoice.InvoiceRepository;
import com.omis.workshopManagementSystemOUSL.repository.item.ItemRepository;
import com.omis.workshopManagementSystemOUSL.repository.specification.SpecificationRepository;
import com.omis.workshopManagementSystemOUSL.service.invoice.InvoiceItemService;
import com.omis.workshopManagementSystemOUSL.service.item.ItemService;
import com.omis.workshopManagementSystemOUSL.service.specification.SpecificationService;
import com.omis.workshopManagementSystemOUSL.utils.exeption_handler.exceptions.ResourceNotFoundException;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;


@Service
@Transactional
public class InvoiceItemServiceImpl implements InvoiceItemService {


    @Autowired
    ModelMapper modelMapper;

    @Autowired
    InvoiceItemRepository invoiceItemRepository;

    @Autowired
    private InvoiceRepository invoiceRepository;

    @Autowired
    private SpecificationRepository specificationRepository;

    @Autowired
    private SpecificationService specificationService;

    @Autowired
    private ItemService itemService;

    private Invoice invoice;
    @Autowired
    private ItemRepository itemRepository;


    @Override
    public InvoiceItemResponseDTO saveInvoiceItem(InvoiceItemRequestDTO invoiceItemRequestDTO) {

        invoice = invoiceRepository.findById(invoiceItemRequestDTO.getInvoiceId()).orElseThrow(() -> new ResourceNotFoundException("Invoice not found with id: " + invoiceItemRequestDTO.getInvoiceId()));

        InvoiceItem invoiceItem = modelMapper.map(invoiceItemRequestDTO, InvoiceItem.class);
        invoiceItem.setInvoice(invoice);
        invoiceItem.setSpecification(specificationRepository.getReferenceById(invoiceItemRequestDTO.getSpecificationId()));
        invoiceItemRepository.save(invoiceItem);

        InvoiceItemResponseDTO invoiceItemResponseDTO = modelMapper.map(invoiceItem, InvoiceItemResponseDTO.class);
        invoiceItemResponseDTO.setSpecification(specificationService.getSpecificationById(invoiceItemRequestDTO.getSpecificationId()));

        List<ItemResponseDTO> savedSerialNumbers = itemService.saveSerialNumbers(invoiceItemRequestDTO.getSerialNumbers(), invoiceItemRequestDTO.getSpecificationId(), invoiceItem.getId());
        invoiceItemResponseDTO.setSerialNumbers(savedSerialNumbers);

        return invoiceItemResponseDTO;
    }

    @Override
    public List<InvoiceItemResponseDTO> updateInvoiceItems(List<InvoiceItemRequestDTO> invoiceItemRequestDTO) {
        return invoiceItemRequestDTO.stream().map(item -> {
            // Fetch the existing InvoiceItem
            InvoiceItem existingInvoiceItem = invoiceItemRepository.findById(item.getId())
                    .orElseThrow(() -> new ResourceNotFoundException("Invoice not found with id: " + item.getId()));

            // Fetch associated specification
            Specification specification = specificationRepository.findById(item.getSpecificationId())
                    .orElseThrow(() -> new ResourceNotFoundException("Specification not found with id: " + item.getSpecificationId()));

            // Fetch existing items for this InvoiceItem
            List<ItemResponseDTO> existingItems = itemService.getAllByInvoiceItemId(item.getId());

            // Handle quantity increase or decrease
            if (specification.isSerialNumberAvailable()) {
                // Handle quantity increase
                if (existingInvoiceItem.getQuantity() < item.getQuantity()) {
                    int additionalItemsNeeded = item.getQuantity() - existingInvoiceItem.getQuantity();
                    for (int i = 0; i < additionalItemsNeeded; i++) {
                        Item newItem = new Item();
                        newItem.setSerialNo(null);
                        newItem.setInvoiceItem(existingInvoiceItem);
                        newItem.setStatus(false);
                        newItem.setSpecification(specification);
                        itemRepository.save(newItem);
                    }
                    existingInvoiceItem.setQuantity(item.getQuantity());
                }

                // Handle quantity decrease
                if (existingInvoiceItem.getQuantity() > item.getQuantity()) {
                    int itemsToRemove = existingInvoiceItem.getQuantity() - item.getQuantity();
                    List<Long> removableItemIds = existingItems.stream()
                            .filter(existingItem -> !existingItem.getStatus())
                            .map(ItemResponseDTO::getItemId)
                            .collect(Collectors.toList());

                    if (removableItemIds.size() >= itemsToRemove) {
                        for (int i = 0; i < itemsToRemove; i++) {
                            Item removableItem = itemRepository.getReferenceById(removableItemIds.get(i));
                            removableItem.setIsDeleted(true);
                            itemRepository.save(removableItem);
                        }
                        existingInvoiceItem.setQuantity(item.getQuantity());
                    } else {
                        int usedItemsCount = existingItems.size() - removableItemIds.size();
                        throw new RuntimeException("Cannot reduce quantity. " + usedItemsCount + " items are already used.");
                    }
                }
            } else {
                // If serial numbers are not available, directly update the quantity
                existingInvoiceItem.setQuantity(item.getQuantity());
            }

            // Update other properties of the existing InvoiceItem
            existingInvoiceItem.setSpecification(specification);
            existingInvoiceItem.setUnitPrice(item.getUnitPrice());
            existingInvoiceItem.setWarrantyPeriod(item.getWarrantyPeriod());
            invoiceItemRepository.save(existingInvoiceItem);

            // Update specification for all associated items
            List<Item> items = itemRepository.findAllByInvoiceItem(existingInvoiceItem);
            items.forEach(itemX -> {
                itemX.setSpecification(existingInvoiceItem.getSpecification());
                itemRepository.save(itemX);
            });

            // Map to response DTO
            InvoiceItemResponseDTO responseDTO = modelMapper.map(existingInvoiceItem, InvoiceItemResponseDTO.class);
            responseDTO.setSpecification(specificationService.getSpecificationById(item.getSpecificationId()));
            responseDTO.setSerialNumbers(itemService.getAllByInvoiceItemId(item.getId()));

            return responseDTO;
        }).collect(Collectors.toList());
    }




    @Override
    public List<InvoiceItemResponseDTO> getAllInvoiceItems(Long invoiceId) {
        List<InvoiceItem> invoiceItems = invoiceItemRepository.findAllByInvoiceAndIsDeletedFalse(invoiceRepository.getReferenceById(invoiceId));
        return invoiceItems.stream().map(item -> {
            InvoiceItemResponseDTO invoiceItemResponseDTO = modelMapper.map(item, InvoiceItemResponseDTO.class);
            invoiceItemResponseDTO.setSpecification(specificationService.getSpecificationById(item.getSpecification().getId()));
            invoiceItemResponseDTO.setSerialNumbers(itemService.getAllByInvoiceItemId(item.getId()));
            return invoiceItemResponseDTO;
        }).collect(Collectors.toList());
    }

    @Override
    public List<InvoiceItemResponseDTO> saveInvoiceItems(List<InvoiceItemRequestDTO> invoiceItemRequestDTOList) {

        // Fetch the invoice based on the provided ID in the first request DTO
        invoice = invoiceRepository.findById(invoiceItemRequestDTOList.get(0).getInvoiceId()).orElseThrow(() -> new ResourceNotFoundException("Invoice not found with id: " + invoiceItemRequestDTOList.get(0).getInvoiceId()));

        // Iterate through the list of invoice item request DTOs
        List<InvoiceItem> invoiceItems = invoiceItemRequestDTOList.stream().map(invoiceItemRequestDTO -> {
            InvoiceItem invoiceItem = modelMapper.map(invoiceItemRequestDTO, InvoiceItem.class);
            invoiceItem.setInvoice(invoice); // Set the invoice for each item
            invoiceItem.setSpecification(specificationRepository.getReferenceById(invoiceItemRequestDTO.getSpecificationId()));
            return invoiceItem;
        }).collect(Collectors.toList());

        // Save the list of invoice items
        invoiceItemRepository.saveAll(invoiceItems);

        // Convert the saved invoice items into response DTOs
        List<InvoiceItemResponseDTO> invoiceItemResponseDTOs = invoiceItems.stream().map(invoiceItem -> modelMapper.map(invoiceItem, InvoiceItemResponseDTO.class)).collect(Collectors.toList());

        return invoiceItemResponseDTOs;
    }

    @Override
    public InvoiceItemResponseDTO deleteInvoiceItem(Long invoiceItemId) {
        InvoiceItem invoiceItem = invoiceItemRepository.findById(invoiceItemId).orElseThrow(() -> new ResourceNotFoundException("Invoice item not found"));
        List<ItemResponseDTO> items = itemService.getAllByInvoiceItemId(invoiceItemId);

        if (!items.isEmpty()) {
            // Check if all serial numbers in all items have status false
            boolean allItemsStatusFalse = items.stream().allMatch(serialNumber -> !serialNumber.getStatus());
            if (allItemsStatusFalse) {
                invoiceItem.setIsDeleted(true);
                invoiceItemRepository.save(invoiceItem);
            } else {
                throw new RuntimeException("Cannot delete invoice item. Some items have already been used in this invoice item.");
            }
        } else {
            invoiceItem.setIsDeleted(true);
            invoiceItemRepository.save(invoiceItem);
        }

        InvoiceItemResponseDTO invoiceItemResponseDTO = modelMapper.map(invoiceItem, InvoiceItemResponseDTO.class);
        invoiceItemResponseDTO.setSpecification(specificationService.getSpecificationById(invoiceItem.getSpecification().getId()));
        invoiceItemResponseDTO.setSerialNumbers(itemService.getAllByInvoiceItemId(invoiceItem.getId()));
        return invoiceItemResponseDTO;
    }

//DTO
//    private Long id;
//    private Long invoiceId;
//    private String itemDescription;
//    private int quantity;
//    private double unitPrice;
//    private int warrentyPeriod;


}


//ENTITY
//    private Long id; // Composite key (invoiceId + invoiceItemId)
//    private Invoice invoice;
//    private String itemDescription;
//    private int quantity;
//    private double unitPrice;
//    private int months;



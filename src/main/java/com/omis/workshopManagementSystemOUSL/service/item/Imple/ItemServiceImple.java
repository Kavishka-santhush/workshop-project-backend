package com.omis.workshopManagementSystemOUSL.service.item.Imple;

import com.omis.workshopManagementSystemOUSL.models.invoice.InvoiceItem;
import com.omis.workshopManagementSystemOUSL.models.item.Item;
import com.omis.workshopManagementSystemOUSL.payload.request.item_creation_request.ItemRequestDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.item_creation_response.ItemResponseDTO;
import com.omis.workshopManagementSystemOUSL.repository.invoice.InvoiceItemRepository;
import com.omis.workshopManagementSystemOUSL.repository.item.ItemRepository;
import com.omis.workshopManagementSystemOUSL.repository.specification.SpecificationRepository;
import com.omis.workshopManagementSystemOUSL.service.item.ItemService;
import com.omis.workshopManagementSystemOUSL.utils.exeption_handler.exceptions.ResourceNotFoundException;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class ItemServiceImple implements ItemService {

    @Autowired
    ModelMapper modelMapper;
    @Autowired
    private ItemRepository itemRepository;
    @Autowired
    private SpecificationRepository specificationRepository;
    @Autowired
    private InvoiceItemRepository invoiceItemRepository;

    @Override
    public List<ItemResponseDTO> searchItemByIdSerialNo(String serialNo) {
        System.out.println("ItemServiceImpl - searchItemByIdSerialNo - serialNo: " + serialNo); // Debug log
        List<Item> items = itemRepository.findBySerialNoContainingIgnoreCaseAndStatusTrueAndIsDeletedFalse(serialNo.trim());
        List<ItemResponseDTO> itemResponseDTOS = items.stream()
                .map(item -> modelMapper.map(item, ItemResponseDTO.class))
                .collect(Collectors.toList());
        System.out.println("ItemServiceImpl - searchItemByIdSerialNo - items found: " + itemResponseDTOS); // Debug log
        return itemResponseDTOS;
    }

    @Override
    public List<ItemResponseDTO> searchItemByIdSerialNoWithInvoiceType(String serialNo, String invoiceType) {
        System.out.println("ItemServiceImpl - searchItemByIdSerialNoWithInvoiceType - serialNo: " + serialNo + ", invoiceType: " + invoiceType); // Debug log
        List<Item> items = itemRepository.findBySerialNoContainingIgnoreCaseAndStatusTrueAndIsDeletedFalseAndInvoiceType(serialNo.trim(), invoiceType);
        List<ItemResponseDTO> itemResponseDTOS = items.stream()
                .map(item -> modelMapper.map(item, ItemResponseDTO.class))
                .collect(Collectors.toList());
        System.out.println("ItemServiceImpl - searchItemByIdSerialNoWithInvoiceType - items found: " + itemResponseDTOS); // Debug log
        return itemResponseDTOS;
    }

    @Override
    public ItemResponseDTO saveItem(ItemRequestDTO itemRequestDTO) {
        Item item = modelMapper.map(itemRequestDTO, Item.class);
        item.setSpecification(specificationRepository.getReferenceById(itemRequestDTO.getSpecificationId()));
        item.setInvoiceItem(invoiceItemRepository.getReferenceById(itemRequestDTO.getInvoiceItemId()));
        item.setIsDeleted(false);
        item.setStatus(true);
        Item savedItem = itemRepository.save(item);
        return modelMapper.map(savedItem, ItemResponseDTO.class);
    }

    @Override
    public ItemResponseDTO getItemById(Long id) {
        Optional<Item> item = itemRepository.findById(id);
        if (item.isPresent()) {
            return modelMapper.map(item.get(), ItemResponseDTO.class);
        }
        return null;
    }

    @Override
    public List<ItemResponseDTO> getAllItems() {
        List<Item> items = itemRepository.findAllByIsDeletedFalse();
        return items.stream()
                .map(item -> modelMapper.map(item, ItemResponseDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<ItemResponseDTO> saveSerialNumbers(List<String> serialNumbers, Long specificationId, Long invoiceItemId) {
        List<ItemResponseDTO> savedSerialNumbers = new ArrayList<>();
        for (String serialNo : serialNumbers) {
            Item item = new Item();
            item.setSerialNo(serialNo.trim());
            item.setSpecification(specificationRepository.getReferenceById(specificationId));
            item.setInvoiceItem(invoiceItemRepository.getReferenceById(invoiceItemId));
            item.setIsDeleted(false);
            item.setStatus(true);
            Item savedEntity = itemRepository.save(item);
            savedSerialNumbers.add(modelMapper.map(savedEntity, ItemResponseDTO.class));
        }
        System.out.println("ItemServiceImpl - saveSerialNumbers - saved: " + savedSerialNumbers); // Debug log
        return savedSerialNumbers;
    }

    @Override
    public List<ItemResponseDTO> updateSerialNumbers(List<ItemResponseDTO> itemRequestDTOS) {
        List<ItemResponseDTO> savedSerialNumbers = new ArrayList<>();
        for (ItemResponseDTO itemRequestDTO : itemRequestDTOS) {
            if (itemRequestDTO.getItemId() != null) {
                Item item = itemRepository.findById(itemRequestDTO.getItemId())
                        .orElseThrow(() -> new ResourceNotFoundException("Item not found with id: " + itemRequestDTO.getItemId()));
                item.setSerialNo(itemRequestDTO.getSerialNo().trim());
                item.setIsDeleted(false);
                item.setStatus(true);
                Item savedItem = itemRepository.save(item);
                savedSerialNumbers.add(modelMapper.map(savedItem, ItemResponseDTO.class));
            } else {
                Item item = new Item();
                item.setSerialNo(itemRequestDTO.getSerialNo().trim());
                item.setSpecification(specificationRepository.getReferenceById(itemRequestDTO.getSpecificationId()));
                item.setInvoiceItem(invoiceItemRepository.getReferenceById(itemRequestDTO.getInvoiceItemId()));
                item.setIsDeleted(false);
                item.setStatus(true);
                Item savedEntity = itemRepository.save(item);
                savedSerialNumbers.add(modelMapper.map(savedEntity, ItemResponseDTO.class));
                Optional<InvoiceItem> invoiceItem = invoiceItemRepository.findById(itemRequestDTO.getInvoiceItemId());
                if (invoiceItem.isPresent()) {
                    int currentQuantity = invoiceItem.get().getQuantity();
                    invoiceItem.get().setQuantity(currentQuantity + 1);
                    invoiceItemRepository.save(invoiceItem.get());
                }
            }
        }
        return savedSerialNumbers;
    }

    @Override
    public List<ItemResponseDTO> getAllByInvoiceItemId(Long invoiceItemId) {
        List<Item> items = itemRepository.findAllByInvoiceItemAndIsDeletedFalse(invoiceItemRepository.getReferenceById(invoiceItemId));
        List<ItemResponseDTO> itemResponseDTOList = items.stream()
                .map(item -> modelMapper.map(item, ItemResponseDTO.class))
                .sorted(Comparator.comparing(ItemResponseDTO::getItemId))
                .collect(Collectors.toList());
        return itemResponseDTOList;
    }
}

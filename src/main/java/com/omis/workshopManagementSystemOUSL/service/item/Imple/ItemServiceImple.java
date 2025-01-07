package com.omis.workshopManagementSystemOUSL.service.item.Imple;

import com.omis.workshopManagementSystemOUSL.models.invoice.InvoiceItem;
import com.omis.workshopManagementSystemOUSL.models.item.Item;
import com.omis.workshopManagementSystemOUSL.payload.request.item_creation_request.ItemRequestDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.invoice.InvoiceResponseDTO;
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
        List<ItemResponseDTO> itemResponseDTOS = itemRepository.findBySerialNoContainingIgnoreCase(serialNo).stream()
                .map(item -> modelMapper.map(item, ItemResponseDTO.class))
                .collect(Collectors.toList());
        return itemResponseDTOS;
    }

    @Override
    public ItemResponseDTO saveItem(ItemRequestDTO itemRequestDTO) {
        Item item = modelMapper.map(itemRequestDTO, Item.class);
        item.setSpecification(specificationRepository.getReferenceById(itemRequestDTO.getSpecificationId()));
        item.setInvoiceItem(invoiceItemRepository.getReferenceById(itemRequestDTO.getInvoiceItemId()));
        itemRepository.save(item);
        return modelMapper.map(item, ItemResponseDTO.class);
    }


    @Override
    public ItemResponseDTO getItemById(Long id) {
        Optional<Item> item = itemRepository.findById(id);
        ItemResponseDTO itemResponseDTO = null;

        if (item.isPresent()) {
            itemResponseDTO = modelMapper.map(item, ItemResponseDTO.class);
            return itemResponseDTO;
        } else {
            return null;
        }
    }

    @Override
    public List<ItemResponseDTO> getAllItems() {
        List<Item> items = itemRepository.findAll();
        List<ItemResponseDTO> itemResponseDTOS = items.stream()
                .map(item -> modelMapper.map(item, ItemResponseDTO.class))
                .collect(Collectors.toList());

        // Return the mapped DTOs
        return itemResponseDTOS;
    }

    @Override
    public List<ItemResponseDTO> saveSerialNumbers(List<String> serialNumbers, Long specificationId, Long invoiceItemId) {
        // List to keep track of saved serial numbers
        List<ItemResponseDTO> savedSerialNumbers = new ArrayList<>();

        for (String serialNo : serialNumbers) {
            // Assuming you have an entity class and repository to save serial numbers
            Item item = new Item();
            item.setSerialNo(serialNo);
            item.setSpecification(specificationRepository.getReferenceById(specificationId));
            item.setInvoiceItem(invoiceItemRepository.getReferenceById(invoiceItemId));

            // Save to database
            Item savedEntity = itemRepository.save(item);

            // Add the saved serial number to the list
            savedSerialNumbers.add(modelMapper.map(savedEntity, ItemResponseDTO.class));
        }

        return savedSerialNumbers; // Return the list of saved serial numbers
    }

    @Override
    public List<ItemResponseDTO> updateSerialNumbers(List<ItemResponseDTO> itemRequestDTOS) {
        // List to keep track of updated serial numbers
        List<ItemResponseDTO> savedSerialNumbers = new ArrayList<>();

        for (ItemResponseDTO itemRequestDTO : itemRequestDTOS) {
            if (itemRequestDTO.getItemId() != null) {
                Item item = itemRepository.findById(itemRequestDTO.getItemId()).orElseThrow(() -> new ResourceNotFoundException("Item not found with id: " + itemRequestDTO.getItemId()));
                item.setSerialNo(itemRequestDTO.getSerialNo());
                itemRepository.save(item);
                savedSerialNumbers.add(modelMapper.map(item, ItemResponseDTO.class));
            } else {
                Item item = new Item();
                item.setSerialNo(itemRequestDTO.getSerialNo());
                item.setSpecification(specificationRepository.getReferenceById(itemRequestDTO.getSpecificationId()));
                item.setInvoiceItem(invoiceItemRepository.getReferenceById(itemRequestDTO.getInvoiceItemId()));

                // Save to database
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
        List<Item> itemResponseDTOS = itemRepository.findAllByInvoiceItemAndIsDeletedFalse(invoiceItemRepository.getReferenceById(invoiceItemId));
        List<ItemResponseDTO> itemResponseDTOList = itemResponseDTOS.stream()
                .map(item -> modelMapper.map(item, ItemResponseDTO.class))
                .collect(Collectors.toList());
        itemResponseDTOList.sort(Comparator.comparing(ItemResponseDTO::getItemId));
        return itemResponseDTOList;
    }

}

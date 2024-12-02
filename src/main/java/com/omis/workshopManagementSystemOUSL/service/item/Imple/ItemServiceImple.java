package com.omis.workshopManagementSystemOUSL.service.item.Imple;

import com.omis.workshopManagementSystemOUSL.models.item.Item;
import com.omis.workshopManagementSystemOUSL.payload.request.item_creation_request.ItemRequestDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.item_creation_response.ItemResponseDTO;
import com.omis.workshopManagementSystemOUSL.repository.invoice.InvoiceItemRepository;
import com.omis.workshopManagementSystemOUSL.repository.item.ItemRepository;
import com.omis.workshopManagementSystemOUSL.repository.specification.SpecificationRepository;
import com.omis.workshopManagementSystemOUSL.service.item.ItemService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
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
    public List<Item> searchItemByIdSerialNo(String serialNo) {
        return itemRepository.findBySerialNoContainingIgnoreCase(serialNo);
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

}

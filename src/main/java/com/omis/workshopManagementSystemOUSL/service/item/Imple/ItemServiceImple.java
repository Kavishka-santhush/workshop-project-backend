package com.omis.workshopManagementSystemOUSL.service.item.Imple;

import com.omis.workshopManagementSystemOUSL.models.item.Item;
import com.omis.workshopManagementSystemOUSL.models.specification.Specification;
import com.omis.workshopManagementSystemOUSL.payload.request.item_creation_request.ItemRequestDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.item_creation_response.ItemResponseDTO;
import com.omis.workshopManagementSystemOUSL.repository.item.ItemRepository;
import com.omis.workshopManagementSystemOUSL.repository.specification.SpecificationRepository;
import com.omis.workshopManagementSystemOUSL.service.item.ItemService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ItemServiceImple implements ItemService {

    @Autowired
    ModelMapper modelMapper;
    @Autowired
    private ItemRepository itemRepository;
    @Autowired
    private SpecificationRepository specificationRepository;

    @Override
    public List<Item> searchItemByIdSerialNo(String serialNo) {
        return itemRepository.findBySerialNoContainingIgnoreCase(serialNo);
    }

    @Override
    public ResponseEntity<ItemResponseDTO> saveItem(ItemRequestDTO itemRequestDTO) {


        Long specificationID = itemRequestDTO.getSpecificationId();
        Specification specification = specificationRepository.getReferenceById(specificationID);

        Item item = new Item();
        item.setItemName(itemRequestDTO.getItemName());
        item.setSerialNo(itemRequestDTO.getSerialNo());
        item.setSpecification(specification);
        itemRepository.save(item);

        return ResponseEntity.ok(modelMapper.map(item, ItemResponseDTO.class));

    }







}

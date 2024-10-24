package com.omis.workshopManagementSystemOUSL.service.item.Imple;

import com.omis.workshopManagementSystemOUSL.models.item.Item;
import com.omis.workshopManagementSystemOUSL.repository.item.ItemRepository;
import com.omis.workshopManagementSystemOUSL.service.item.ItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ItemServiceImple implements ItemService {

    @Autowired
    private ItemRepository itemRepository;

    @Override
    public List<Item> searchItemByIdSerialNo(String serialNo) {
        return itemRepository.findBySerialNoContainingIgnoreCase(serialNo);
    }
}

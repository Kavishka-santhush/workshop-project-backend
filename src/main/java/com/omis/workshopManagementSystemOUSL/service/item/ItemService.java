package com.omis.workshopManagementSystemOUSL.service.item;

import com.omis.workshopManagementSystemOUSL.models.item.Item;

import java.util.List;
import java.util.Optional;

public interface ItemService {
    List<Item> searchItemByIdSerialNo(String serialNo);
}

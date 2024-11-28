package com.omis.workshopManagementSystemOUSL.service.item;

import com.omis.workshopManagementSystemOUSL.models.item.Item;
import com.omis.workshopManagementSystemOUSL.payload.request.item_creation_request.ItemRequestDTO;
import com.omis.workshopManagementSystemOUSL.payload.request.specification_request.SpecificationRequestDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.item_creation_response.ItemResponseDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.specification_response.SpecificationResponseDTO;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.Optional;

public interface ItemService {
    List<Item> searchItemByIdSerialNo(String serialNo);

    public ResponseEntity<ItemResponseDTO> saveItem(ItemRequestDTO itemRequestDTO);



}

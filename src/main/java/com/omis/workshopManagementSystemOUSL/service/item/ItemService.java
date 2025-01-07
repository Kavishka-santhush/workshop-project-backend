package com.omis.workshopManagementSystemOUSL.service.item;

import com.omis.workshopManagementSystemOUSL.models.item.Item;
import com.omis.workshopManagementSystemOUSL.payload.request.item_creation_request.ItemRequestDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.item_creation_response.ItemResponseDTO;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface ItemService {
    List<ItemResponseDTO> searchItemByIdSerialNo(String serialNo);
    ItemResponseDTO saveItem(ItemRequestDTO itemRequestDTO);
    ItemResponseDTO getItemById(Long id);
    List<ItemResponseDTO> getAllItems();
    List<ItemResponseDTO> saveSerialNumbers(List<String> serialNumbers, Long specificationId, Long invoiceItemId);
    List<ItemResponseDTO> getAllByInvoiceItemId(Long invoiceItemId);
    List<ItemResponseDTO> updateSerialNumbers(List<ItemResponseDTO> itemRequestDTOS);
}

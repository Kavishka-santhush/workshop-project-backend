package com.omis.workshopManagementSystemOUSL.service.item;

import com.omis.workshopManagementSystemOUSL.payload.request.item_creation_request.ItemRequestDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.item_creation_response.ItemResponseDTO;

import java.util.List;

public interface ItemService {
    List<ItemResponseDTO> searchItemByIdSerialNo(String serialNo);
    List<ItemResponseDTO> searchItemByIdSerialNoWithInvoiceType(String serialNo, String invoiceType);
    ItemResponseDTO saveItem(ItemRequestDTO itemRequestDTO);
    ItemResponseDTO getItemById(Long id);
    List<ItemResponseDTO> getAllItems();
    List<ItemResponseDTO> saveSerialNumbers(List<String> serialNumbers, Long specificationId, Long invoiceItemId);
    List<ItemResponseDTO> getAllByInvoiceItemId(Long invoiceItemId);
    List<ItemResponseDTO> updateSerialNumbers(List<ItemResponseDTO> itemRequestDTOS);
}

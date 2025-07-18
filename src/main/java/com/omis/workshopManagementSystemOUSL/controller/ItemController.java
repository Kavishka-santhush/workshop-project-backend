package com.omis.workshopManagementSystemOUSL.controller;

import com.omis.workshopManagementSystemOUSL.payload.request.item_creation_request.ItemRequestDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.item_creation_response.ItemResponseDTO;
import com.omis.workshopManagementSystemOUSL.service.item.ItemService;
import com.omis.workshopManagementSystemOUSL.wrappers.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/v1/items")
public class ItemController {

    @Autowired
    private ItemService itemService;

    @PostMapping("/search")
    public ResponseEntity<ApiResponse<List<ItemResponseDTO>>> searchItemBySerialNo(
            @RequestParam String serialNo,
            @RequestParam(required = false) String invoiceType) {
        System.out.println("ItemController - searchItemBySerialNo - serialNo: " + serialNo + ", invoiceType: " + invoiceType); // Debug log
        List<ItemResponseDTO> items = invoiceType == null
                ? itemService.searchItemByIdSerialNo(serialNo)
                : itemService.searchItemByIdSerialNoWithInvoiceType(serialNo, invoiceType);
        System.out.println("ItemController - searchItemBySerialNo - items: " + items); // Debug log
        ApiResponse<List<ItemResponseDTO>> response = new ApiResponse<>(HttpStatus.OK.value(), "Items fetched successfully", items);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PostMapping("/add")
    public ResponseEntity<ApiResponse<ItemResponseDTO>> saveItem(@RequestBody ItemRequestDTO itemRequestDTO) {
        ItemResponseDTO itemResponseDTO = itemService.saveItem(itemRequestDTO);
        ApiResponse<ItemResponseDTO> response = new ApiResponse<>(HttpStatus.OK.value(), "Item Added successfully", itemResponseDTO);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PostMapping("/update")
    public ResponseEntity<ApiResponse<List<ItemResponseDTO>>> updateSerialNumber(@RequestBody List<ItemResponseDTO> itemRequestDTO) {
        List<ItemResponseDTO> itemResponseDTO = itemService.updateSerialNumbers(itemRequestDTO);
        ApiResponse<List<ItemResponseDTO>> response = new ApiResponse<>(HttpStatus.OK.value(), "Serial numbers updated successfully", itemResponseDTO);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ItemResponseDTO>> getItemByID(@PathVariable long id) {
        ItemResponseDTO itemResponseDTO = itemService.getItemById(id);
        if (itemResponseDTO == null) {
            ApiResponse<ItemResponseDTO> response = new ApiResponse<>(HttpStatus.NOT_FOUND.value(), "Item does not exist", itemResponseDTO);
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        } else {
            ApiResponse<ItemResponseDTO> response = new ApiResponse<>(HttpStatus.OK.value(), "Item fetched successfully", itemResponseDTO);
            return new ResponseEntity<>(response, HttpStatus.OK);
        }
    }

    @GetMapping("/getAllItems")
    public ResponseEntity<ApiResponse<List<ItemResponseDTO>>> getAllItems() {
        List<ItemResponseDTO> itemResponseDTOS = itemService.getAllItems();
        ApiResponse<List<ItemResponseDTO>> response = new ApiResponse<>(HttpStatus.OK.value(), "Items fetched successfully", itemResponseDTOS);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}
package com.omis.workshopManagementSystemOUSL.controller;


import com.omis.workshopManagementSystemOUSL.payload.request.invoice.InvoiceItemRequestDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.invoice.InvoiceItemResponseDTO;
import com.omis.workshopManagementSystemOUSL.repository.invoice.InvoiceRepository;
import com.omis.workshopManagementSystemOUSL.service.invoice.InvoiceItemService;
import com.omis.workshopManagementSystemOUSL.wrappers.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/api/v1/invoiceItem")
@CrossOrigin
public class InvoiceItemController {

    @Autowired
    InvoiceItemService invoiceItemService;


    @PostMapping("/add")
    public ResponseEntity<ApiResponse<InvoiceItemResponseDTO>> saveInvoiceItem(@RequestBody InvoiceItemRequestDTO invoiceItem) {

        InvoiceItemResponseDTO invoiceItemResponseDTO = invoiceItemService.saveInvoiceItem(invoiceItem);
        ApiResponse<InvoiceItemResponseDTO> response = new ApiResponse<>(HttpStatus.OK.value(), "Invoice item Added successfully" , invoiceItemResponseDTO);
        return new ResponseEntity<>(response, HttpStatus.OK);

    }




    @PostMapping("/addmultiple")
    public ResponseEntity<ApiResponse<List<InvoiceItemResponseDTO>>> saveInvoiceItems(@RequestBody List<InvoiceItemRequestDTO> invoiceItems) {

        List<InvoiceItemResponseDTO> invoiceItemResponseDTOs = invoiceItemService.saveInvoiceItems(invoiceItems);
        ApiResponse<List<InvoiceItemResponseDTO>> response = new ApiResponse<>(HttpStatus.OK.value(), "Invoice items added successfully", invoiceItemResponseDTOs);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }


}

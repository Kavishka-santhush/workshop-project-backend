package com.omis.workshopManagementSystemOUSL.controller;


import com.omis.workshopManagementSystemOUSL.payload.request.invoice.InvoiceItemRequestDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.invoice.InvoiceItemResponseDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.item_creation_response.ItemResponseDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.type_response.TypeResponseDTO;
import com.omis.workshopManagementSystemOUSL.repository.invoice.InvoiceRepository;
import com.omis.workshopManagementSystemOUSL.service.invoice.InvoiceItemService;
import com.omis.workshopManagementSystemOUSL.payload.response.api_response.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping(value = "/api/v1/invoiceItem")
public class InvoiceItemController {

    @Autowired
    InvoiceItemService invoiceItemService;


    @PostMapping("/add")
    public ResponseEntity<ApiResponse<InvoiceItemResponseDTO>> saveInvoiceItem(@RequestBody InvoiceItemRequestDTO invoiceItem) {

        InvoiceItemResponseDTO invoiceItemResponseDTO = invoiceItemService.saveInvoiceItem(invoiceItem);
        ApiResponse<InvoiceItemResponseDTO> response = new ApiResponse<>(invoiceItemResponseDTO, "Invoice item Added Successfully");
        return new ResponseEntity<>(response, HttpStatus.OK);

    }

    @PostMapping("/update")
    public ResponseEntity<ApiResponse<List<InvoiceItemResponseDTO>>> saveInvoiceItem(@RequestBody List<InvoiceItemRequestDTO> invoiceItems) {

        List<InvoiceItemResponseDTO> invoiceItemResponseDTO = invoiceItemService.updateInvoiceItems(invoiceItems);
        ApiResponse<List<InvoiceItemResponseDTO>> response = new ApiResponse<>(invoiceItemResponseDTO, "Invoice items Updated Successfully");
        return new ResponseEntity<>(response, HttpStatus.OK);

    }




    @PostMapping("/addmultiple")
    public ResponseEntity<ApiResponse<List<InvoiceItemResponseDTO>>> saveInvoiceItems(@RequestBody List<InvoiceItemRequestDTO> invoiceItems) {

        List<InvoiceItemResponseDTO> invoiceItemResponseDTOs = invoiceItemService.saveInvoiceItems(invoiceItems);
        ApiResponse<List<InvoiceItemResponseDTO>> response = new ApiResponse<>(invoiceItemResponseDTOs, "Invoice items added successfully");

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @DeleteMapping("/delete")
    public ResponseEntity<ApiResponse<InvoiceItemResponseDTO>> deleteInvoiceItem(@RequestParam Long invoice_item_id) {
        InvoiceItemResponseDTO invoiceItemResponseDTO = invoiceItemService.deleteInvoiceItem(invoice_item_id);
        ApiResponse<InvoiceItemResponseDTO> response = new ApiResponse<>(
                invoiceItemResponseDTO, "Invoice Item Deleted Successfully"
        );
        // Return the response
        return ResponseEntity.ok().body(response);
    }


}

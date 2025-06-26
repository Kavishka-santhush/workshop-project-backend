package com.omis.workshopManagementSystemOUSL.controller;


import com.omis.workshopManagementSystemOUSL.payload.request.invoice.InvoiceRequestDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.invoice.InvoiceResponseDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.supplier_response.SupplierResponseDTO;
import com.omis.workshopManagementSystemOUSL.service.invoice.impl.InvoiceServiceImpl;
import com.omis.workshopManagementSystemOUSL.payload.response.api_response.ApiResponse;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping(value = "/api/v1/invoice")
public class InvoiceController {


    @Autowired
    InvoiceServiceImpl invoiceServiceImple;

    @Autowired
    ModelMapper modelMapper;

    @GetMapping("/get_all")
    public ResponseEntity<?> getAllInvoiceData(Pageable pageable) {
        Page<InvoiceResponseDTO> invoiceData = invoiceServiceImple.getAllInvoiceData(pageable);
        ApiResponse<Page<InvoiceResponseDTO>> response = new ApiResponse<>(
                invoiceData, ""
        );
        return ResponseEntity.ok().body(response);
    }

    @GetMapping("/getInvoice/{id}")
    public ResponseEntity<ApiResponse<InvoiceResponseDTO>> getInvoiceById(@PathVariable long id) {

        InvoiceResponseDTO invoiceResponseDTO = invoiceServiceImple.getInvoiceById(id);

        if (invoiceResponseDTO != null) {
            ApiResponse<InvoiceResponseDTO> response = new ApiResponse<>(invoiceResponseDTO, "Invoice fetched Successfully");
            return new ResponseEntity<>(response, HttpStatus.OK);
        } else {
            ApiResponse<InvoiceResponseDTO> response = new ApiResponse<>(invoiceResponseDTO, "Invoice does not exist");
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }

    }

    @PostMapping("/find")
    public ResponseEntity<?> searchInvoice(@RequestParam(required = false) String user_input, Pageable pageable) {
        ApiResponse<Page<InvoiceResponseDTO>> response = new ApiResponse<>(
                invoiceServiceImple.findInvoice(user_input, pageable), ""
        );
        return ResponseEntity.ok(response);
    }

    @PostMapping("/save")
    public ResponseEntity<ApiResponse<InvoiceResponseDTO>> saveInvoice(@RequestBody InvoiceRequestDTO invoiceRequestDTO) {
        InvoiceResponseDTO invoiceResponseDTO = invoiceServiceImple.saveInvoice(invoiceRequestDTO);
        ApiResponse<InvoiceResponseDTO> response = new ApiResponse<>(invoiceResponseDTO, "Order Saved Successfully");
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @DeleteMapping("/delete")
    public ResponseEntity<ApiResponse<String>> deleteInvoice(@RequestParam Long invoice_id) {
        String invoiceResponseDTO = invoiceServiceImple.deleteInvoice(invoice_id);
        ApiResponse<String> response = new ApiResponse<>(invoiceResponseDTO, "Invoice Deleted Successfully");
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PatchMapping("/update")
    public ResponseEntity<ApiResponse<InvoiceResponseDTO>> updateInvoice(@RequestBody InvoiceRequestDTO invoiceRequestDTO) {
        InvoiceResponseDTO invoiceResponseDTO = invoiceServiceImple.updateInvoice(invoiceRequestDTO);
        ApiResponse<InvoiceResponseDTO> response = new ApiResponse<>(invoiceResponseDTO, "Invoice Updated Successfully");
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}

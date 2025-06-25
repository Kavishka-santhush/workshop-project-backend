package com.omis.workshopManagementSystemOUSL.controller.type_controller;

import com.omis.workshopManagementSystemOUSL.payload.response.api_response.ApiResponse;
import com.omis.workshopManagementSystemOUSL.payload.response.type_response.TypeResponseDTO;
import com.omis.workshopManagementSystemOUSL.service.type.InvoiceTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/v1/type/invoice_type")
public class InvoiceTypeController {
    @Autowired
    InvoiceTypeService invoiceTypeService;

    @GetMapping("/get_all")
    public ResponseEntity<?> getInvoiceTypes() {
        List<TypeResponseDTO> invoiceTypes = invoiceTypeService.getAllCategories();
        ApiResponse<List<TypeResponseDTO>> response = new ApiResponse<>(
                invoiceTypes, ""
        );
        return ResponseEntity.ok().body(response);
    }

    @PostMapping("/add")
    public ResponseEntity<?> setInvoiceType(@RequestParam String category_name) {
        // Set the type using the service method
        TypeResponseDTO responseDTO = invoiceTypeService.setCategory(category_name);
        ApiResponse<TypeResponseDTO> response = new ApiResponse<>(
                responseDTO, "Invoice Type Added Successfully"
        );
        // Return the response
        return ResponseEntity.ok().body(response);
    }

    @PatchMapping("/patch")
    public ResponseEntity<?> editInvoiceType(@RequestParam Long invoice_type_id, @RequestParam String new_category_name) {
        // Call the service method to edit the type
        TypeResponseDTO updatedCategory = invoiceTypeService.editCategory(invoice_type_id, new_category_name);
        ApiResponse<TypeResponseDTO> response = new ApiResponse<>(
                updatedCategory, "Invoice Type Edited Successfully"
        );
        // Return the updated type details
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @DeleteMapping("/delete")
    public ResponseEntity<?> deleteInvoiceType(@RequestParam Long invoice_type_id) {
        // Call the service method to delete the type and return its details
        TypeResponseDTO deletedCategory = invoiceTypeService.deleteCategory(invoice_type_id);
        ApiResponse<TypeResponseDTO> response = new ApiResponse<>(
                deletedCategory, "Invoice Type Deleted Successfully"
        );
        // Return the deleted type details with an OK StatusService
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}

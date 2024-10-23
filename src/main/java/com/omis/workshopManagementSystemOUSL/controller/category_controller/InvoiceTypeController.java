package com.omis.workshopManagementSystemOUSL.controller.category_controller;

import com.omis.workshopManagementSystemOUSL.payload.response.category_response.CategoryResponseDTO;
import com.omis.workshopManagementSystemOUSL.service.category.InvoiceTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/category/invoice_type")
public class InvoiceTypeController {
    @Autowired
    InvoiceTypeService invoiceTypeService;

    @GetMapping("/get_all")
    public ResponseEntity<?> getItemTypes() {
        return ResponseEntity.ok().body(invoiceTypeService.getAllCategories());
    }

    @PostMapping("/add")
    public ResponseEntity<CategoryResponseDTO> setItemType(@RequestParam String category_name) {
        // Set the category using the service method
        CategoryResponseDTO responseDTO = invoiceTypeService.setCategory(category_name);
        // Return the response
        return ResponseEntity.ok().body(responseDTO);
    }

    @PatchMapping("/patch")
    public ResponseEntity<CategoryResponseDTO> editItemType(@RequestParam Long invoice_type_id, @RequestParam String new_category_name) {
        // Call the service method to edit the category
        CategoryResponseDTO updatedCategory = invoiceTypeService.editCategory(invoice_type_id, new_category_name);
        // Return the updated category details
        return new ResponseEntity<>(updatedCategory, HttpStatus.OK);
    }

    @DeleteMapping("/delete")
    public ResponseEntity<CategoryResponseDTO> deleteItemType(@RequestParam Long invoice_type_id) {
        // Call the service method to delete the category and return its details
        CategoryResponseDTO deletedCategory = invoiceTypeService.deleteCategory(invoice_type_id);
        // Return the deleted category details with an OK status
        return new ResponseEntity<>(deletedCategory, HttpStatus.OK);
    }
}

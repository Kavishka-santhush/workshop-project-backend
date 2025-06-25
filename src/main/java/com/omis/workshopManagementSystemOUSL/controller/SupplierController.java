package com.omis.workshopManagementSystemOUSL.controller;

import com.omis.workshopManagementSystemOUSL.payload.request.supplier_request.SupplierRequestDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.api_response.ApiResponse;
import com.omis.workshopManagementSystemOUSL.payload.response.supplier_response.SupplierResponseDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.type_response.TypeResponseDTO;
import com.omis.workshopManagementSystemOUSL.service.supplier.SupplierService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

//@CrossOrigin(origins = "http://localhost:5173/")
@RestController
@RequestMapping("/api/v1")
public class SupplierController {

    @Autowired
    private SupplierService supplierService;

    @PostMapping("/addsupplier")
    public ResponseEntity<?> createSupplier(@RequestBody SupplierRequestDTO supplierRequestDTO) {
        SupplierResponseDTO supplier = supplierService.createSupplier(supplierRequestDTO);
        ApiResponse<SupplierResponseDTO> response = new ApiResponse<>(
                supplier, "Supplier Added Successfully."
        );
        return ResponseEntity.ok(response);
    }

    @PatchMapping("/updatesupplier/{id}")
    public ResponseEntity<?> updateSupplier(@PathVariable Long id, @RequestBody SupplierRequestDTO supplierRequestDTO) {
        ApiResponse<SupplierResponseDTO> response = new ApiResponse<>(
                supplierService.updateSupplier(id, supplierRequestDTO), "Supplier Updated Successfully."
        );
        return ResponseEntity.ok(response);
    }

    @PostMapping("/supplier/find")
    public ResponseEntity<?> searchSupplierByName(@RequestParam String user_input) {
        ApiResponse<List<SupplierResponseDTO>> response = new ApiResponse<>(
                supplierService.findSupplier(user_input), ""
        );
        return ResponseEntity.ok(response);
    }

    @GetMapping("/supplier/{id}")
    public ResponseEntity<?> getSupplierById(@PathVariable Long id) {
        ApiResponse<SupplierResponseDTO> response = new ApiResponse<>(
                supplierService.getSupplierById(id), ""
        );
        return ResponseEntity.ok(response);
    }

    @GetMapping("/suppliers")
    public ResponseEntity<?> getAllSuppliers() {
        ApiResponse<List<SupplierResponseDTO>> response = new ApiResponse<>(
                supplierService.getAllSuppliers(), ""
        );
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/deleteSupplier/{id}")
    public ResponseEntity<?> deleteSupplier(@PathVariable Long id) {
        supplierService.deleteSupplier(id);
        ApiResponse<SupplierResponseDTO> response = new ApiResponse<>(
                null, "Supplier marked as deleted successfully."
        );
        return ResponseEntity.ok(response);
    }

}
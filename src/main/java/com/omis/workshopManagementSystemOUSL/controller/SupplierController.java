package com.omis.workshopManagementSystemOUSL.controller;

import com.omis.workshopManagementSystemOUSL.models.suppliers.Supplier;
import com.omis.workshopManagementSystemOUSL.payload.request.SupplierRequestDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.SupplierResponseDTO;
import com.omis.workshopManagementSystemOUSL.service.category.SupplierService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/v1")
public class SupplierController {

    @Autowired
    private SupplierService supplierService;

    @PostMapping("/addsupplier")
    public ResponseEntity<SupplierResponseDTO> createSupplier(@RequestBody SupplierRequestDTO supplierRequestDTO) {
        return ResponseEntity.ok(supplierService.createSupplier(supplierRequestDTO));
    }

    @PutMapping("/updatesupplier/{id}")
    public ResponseEntity<SupplierResponseDTO> updateSupplier(@PathVariable Long id, @RequestBody SupplierRequestDTO supplierRequestDTO) {
        return ResponseEntity.ok(supplierService.updateSupplier(id, supplierRequestDTO));
    }

    @GetMapping("/supplier/{id}")
    public ResponseEntity<SupplierResponseDTO> getSupplierById(@PathVariable Long id) {
        return ResponseEntity.ok(supplierService.getSupplierById(id));
    }

    @GetMapping("/suppliers")
    public ResponseEntity<List<SupplierResponseDTO>> getAllSuppliers() {
        return ResponseEntity.ok(supplierService.getAllSuppliers());
    }

    @DeleteMapping("/deleteSupplier/{id}")
    public ResponseEntity<Void> deleteSupplier(@PathVariable Long id) {
        supplierService.deleteSupplier(id);
        return ResponseEntity.noContent().build();
    }
}
package com.omis.workshopManagementSystemOUSL.service.category;

import com.omis.workshopManagementSystemOUSL.models.suppliers.Supplier;
import com.omis.workshopManagementSystemOUSL.payload.request.SupplierRequestDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.SupplierResponseDTO;

import java.util.List;

public interface SupplierService {
    SupplierResponseDTO createSupplier(SupplierRequestDTO supplierRequestDTO);
    SupplierResponseDTO updateSupplier(Long id, SupplierRequestDTO supplierRequestDTO);
    SupplierResponseDTO getSupplierById(Long id);
    List<SupplierResponseDTO> getAllSuppliers();
    void deleteSupplier(Long id);
}
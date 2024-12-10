package com.omis.workshopManagementSystemOUSL.service.supplier;

import com.omis.workshopManagementSystemOUSL.payload.request.supplier_request.SupplierRequestDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.supplier_response.SupplierResponseDTO;

import java.util.List;

public interface SupplierService {
    SupplierResponseDTO createSupplier(SupplierRequestDTO supplierRequestDTO);
    SupplierResponseDTO updateSupplier(Long id, SupplierRequestDTO supplierRequestDTO);
    SupplierResponseDTO getSupplierById(Long id);
    List<SupplierResponseDTO> getAllSuppliers();
    void deleteSupplier(Long id);
    List<SupplierResponseDTO> findSupplier(String userInput);
}
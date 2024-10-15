package com.omis.workshopManagementSystemOUSL.service.category;

import com.omis.workshopManagementSystemOUSL.models.suppliers.Supplier;

import java.util.List;

public interface SupplierService {

    List<Supplier> getAllSuppliers();

    Supplier addSupplier(Supplier supplier);

    Supplier updateSupplier(Long id, Supplier supplierDetails);

    void deleteSupplier(Long id);
}
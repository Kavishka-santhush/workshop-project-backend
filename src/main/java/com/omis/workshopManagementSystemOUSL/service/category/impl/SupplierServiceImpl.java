package com.omis.workshopManagementSystemOUSL.service.category.impl;

import com.omis.workshopManagementSystemOUSL.models.suppliers.Supplier;
import com.omis.workshopManagementSystemOUSL.repository.SupplierRepository;
import com.omis.workshopManagementSystemOUSL.service.category.SupplierService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SupplierServiceImpl implements SupplierService {

    @Autowired
    private SupplierRepository supplierRepository;

    @Override
    public List<Supplier> getAllSuppliers() {
        return supplierRepository.findAll();
    }

    @Override
    public Supplier addSupplier(Supplier supplier) {
        return supplierRepository.save(supplier);
    }

    @Override
    public Supplier updateSupplier(Long id, Supplier supplierDetails) {
        Supplier supplier = supplierRepository.findById(id).orElseThrow();
        supplier.setSupplierName(supplierDetails.getSupplierName());
        supplier.setSupplierAddress(supplierDetails.getSupplierAddress());
        supplier.setContactNumber(supplierDetails.getContactNumber());
        supplier.setEmailAddress(supplierDetails.getEmailAddress());
        return supplierRepository.save(supplier);
    }

    @Override
    public void deleteSupplier(Long id) {
        supplierRepository.deleteById(id);
    }
}
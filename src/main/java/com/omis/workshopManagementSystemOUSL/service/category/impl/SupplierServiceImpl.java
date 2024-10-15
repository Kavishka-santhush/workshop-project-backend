package com.omis.workshopManagementSystemOUSL.service.category.impl;

import com.omis.workshopManagementSystemOUSL.models.suppliers.Supplier;
import com.omis.workshopManagementSystemOUSL.payload.request.SupplierRequestDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.SupplierResponseDTO;
import com.omis.workshopManagementSystemOUSL.repository.SupplierRepository;
import com.omis.workshopManagementSystemOUSL.service.category.SupplierService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class SupplierServiceImpl implements SupplierService {

    @Autowired
    private SupplierRepository supplierRepository;

    @Autowired
    private ModelMapper modelMapper;

    @Override
    public SupplierResponseDTO createSupplier(SupplierRequestDTO supplierRequestDTO) {
        Supplier supplier = modelMapper.map(supplierRequestDTO, Supplier.class);
        supplier = supplierRepository.save(supplier);
        return modelMapper.map(supplier, SupplierResponseDTO.class);
    }

    @Override
    public SupplierResponseDTO updateSupplier(Long id, SupplierRequestDTO supplierRequestDTO) {
        Supplier supplier = supplierRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Supplier not found"));
        modelMapper.map(supplierRequestDTO, supplier);
        supplier = supplierRepository.save(supplier);
        return modelMapper.map(supplier, SupplierResponseDTO.class);
    }

    @Override
    public SupplierResponseDTO getSupplierById(Long id) {
        Supplier supplier = supplierRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Supplier not found"));
        return modelMapper.map(supplier, SupplierResponseDTO.class);
    }

    @Override
    public List<SupplierResponseDTO> getAllSuppliers() {
        return supplierRepository.findAll()
                .stream()
                .map(supplier -> modelMapper.map(supplier, SupplierResponseDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public void deleteSupplier(Long id) {
        supplierRepository.deleteById(id);
    }
}
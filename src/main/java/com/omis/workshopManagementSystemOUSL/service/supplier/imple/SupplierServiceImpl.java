package com.omis.workshopManagementSystemOUSL.service.supplier.imple;

import com.omis.workshopManagementSystemOUSL.models.supplier.Supplier;
import com.omis.workshopManagementSystemOUSL.models.type.SubCategoryType;
import com.omis.workshopManagementSystemOUSL.payload.request.supplier_request.SupplierRequestDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.supplier_response.SupplierResponseDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.type_response.TypeResponseDTO;
import com.omis.workshopManagementSystemOUSL.repository.supplier.SupplierRepository;
import com.omis.workshopManagementSystemOUSL.service.supplier.SupplierService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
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
        List<Supplier> activeSuppliers = supplierRepository.findActiveById();
        return activeSuppliers.stream()
                .map(supplier -> modelMapper.map(supplier, SupplierResponseDTO.class))
                .collect(Collectors.toList());
    }


    @Override
    public void deleteSupplier(Long id) {
        Supplier supplier = supplierRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Supplier not found"));

        supplier.setIsDeleted(true);
        supplierRepository.save(supplier);
    }

    @Override
    public List<SupplierResponseDTO> findSupplier(String userInput) {
        Pageable pageable = PageRequest.of(0, 5); // Page 0, max 5 results
        List<Supplier> suppliers = supplierRepository.findBySupplierNameIgnoreCaseContaining(userInput, pageable);

        return suppliers.stream()
                .map(supplier -> new SupplierResponseDTO(supplier.getId(), supplier.getSupplierName(), supplier.getSupplierAddress(), supplier.getContactNumber(), supplier.getEmailAddress()))
                .collect(Collectors.toList());
    }
}
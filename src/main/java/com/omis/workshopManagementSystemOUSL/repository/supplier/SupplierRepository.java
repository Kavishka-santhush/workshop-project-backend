package com.omis.workshopManagementSystemOUSL.repository.supplier;

import com.omis.workshopManagementSystemOUSL.models.supplier.Supplier;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SupplierRepository extends JpaRepository<Supplier, Long> {
    List<Supplier> findBySupplierNameIgnoreCaseContaining(String userInput, Pageable pageable);
}

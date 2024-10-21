package com.omis.workshopManagementSystemOUSL.repository.supplier;

import com.omis.workshopManagementSystemOUSL.models.supplier.Supplier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SupplierRepository extends JpaRepository<Supplier, Long> {
}

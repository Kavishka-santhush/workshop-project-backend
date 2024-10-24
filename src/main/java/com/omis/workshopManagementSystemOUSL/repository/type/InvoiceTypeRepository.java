package com.omis.workshopManagementSystemOUSL.repository.type;

import com.omis.workshopManagementSystemOUSL.models.type.InvoiceType;

import java.util.List;
import java.util.Optional;

public interface InvoiceTypeRepository extends TypeRepository<InvoiceType> {
    List<InvoiceType> findByIsDeletedFalse();
    Optional<Object> findByTypeNameIgnoreCase(String normalizedNewCategoryName);
}

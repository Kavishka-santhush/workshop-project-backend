package com.omis.workshopManagementSystemOUSL.repository.category;

import com.omis.workshopManagementSystemOUSL.models.category.InvoiceType;
import com.omis.workshopManagementSystemOUSL.models.category.ItemType;

import java.util.List;
import java.util.Optional;

public interface InvoiceTypeRepository extends CategoryRepository<InvoiceType>{
    List<InvoiceType> findByIsDeletedFalse();
    Optional<Object> findByCategoryNameIgnoreCase(String normalizedNewCategoryName);
}

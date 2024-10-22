package com.omis.workshopManagementSystemOUSL.repository.category;

import com.omis.workshopManagementSystemOUSL.models.category.InvoiceType;
import com.omis.workshopManagementSystemOUSL.models.category.RoleType;

import java.util.List;
import java.util.Optional;

public interface RoleTypeRepository extends CategoryRepository<RoleType>{
    List<RoleType> findByIsDeletedFalse();
    Optional<Object> findByCategoryNameIgnoreCase(String normalizedNewCategoryName);
}

package com.omis.workshopManagementSystemOUSL.repository.category;

import com.omis.workshopManagementSystemOUSL.models.category.SpecComponentType;

import java.util.List;
import java.util.Optional;

public interface SpecComponentTypeRepository extends CategoryRepository<SpecComponentType>{
    List<SpecComponentType> findByIsDeletedFalse();
    Optional<Object> findByCategoryNameIgnoreCase(String normalizedNewCategoryName);
}

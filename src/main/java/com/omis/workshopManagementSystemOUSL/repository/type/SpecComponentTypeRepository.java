package com.omis.workshopManagementSystemOUSL.repository.type;

import com.omis.workshopManagementSystemOUSL.models.type.SpecComponentType;

import java.util.List;
import java.util.Optional;

public interface SpecComponentTypeRepository extends TypeRepository<SpecComponentType> {
    List<SpecComponentType> findByIsDeletedFalse();
    Optional<Object> findByTypeNameIgnoreCase(String normalizedNewCategoryName);
}

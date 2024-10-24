package com.omis.workshopManagementSystemOUSL.repository.type;

import com.omis.workshopManagementSystemOUSL.models.type.TypeType;

import java.util.List;
import java.util.Optional;

public interface TypeTypeRepository extends TypeRepository<TypeType> {
    Optional<TypeType> findByTypeNameIgnoreCase(String normalizedCategoryName);
    List<TypeType> findByIsDeletedFalse();
}

package com.omis.workshopManagementSystemOUSL.repository.type;

import com.omis.workshopManagementSystemOUSL.models.type.RoleType;

import java.util.List;
import java.util.Optional;

public interface RoleTypeRepository extends TypeRepository<RoleType> {
    List<RoleType> findByIsDeletedFalse();
    Optional<Object> findByTypeNameIgnoreCase(String normalizedNewCategoryName);
}

package com.omis.workshopManagementSystemOUSL.repository.type;

import com.omis.workshopManagementSystemOUSL.models.type.ItemType;

import java.util.List;
import java.util.Optional;

public interface ItemTypeRepository extends TypeRepository<ItemType> {
    Optional<ItemType> findByTypeNameIgnoreCase(String normalizedCategoryName);
    List<ItemType> findByIsDeletedFalse();

}

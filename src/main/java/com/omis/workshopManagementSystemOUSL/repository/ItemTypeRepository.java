package com.omis.workshopManagementSystemOUSL.repository;

import com.omis.workshopManagementSystemOUSL.models.category.ItemSubType;
import com.omis.workshopManagementSystemOUSL.models.category.ItemType;

import java.util.List;
import java.util.Optional;

public interface ItemTypeRepository extends CategoryRepository<ItemType>{
    Optional<ItemType> findByCategoryNameIgnoreCase(String normalizedCategoryName);
    List<ItemType> findByIsDeletedFalse();
}

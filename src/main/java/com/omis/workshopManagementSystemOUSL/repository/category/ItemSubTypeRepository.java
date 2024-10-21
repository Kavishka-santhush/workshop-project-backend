package com.omis.workshopManagementSystemOUSL.repository.category;

import com.omis.workshopManagementSystemOUSL.models.category.ItemSubType;
import com.omis.workshopManagementSystemOUSL.models.category.ItemType;

import java.util.List;
import java.util.Optional;

public interface ItemSubTypeRepository extends CategoryRepository<ItemSubType>{
    List<ItemSubType> findByItemType(ItemType itemType);
    Optional<ItemSubType> findByCategoryNameIgnoreCase(String normalizedCategoryName);
    List<ItemSubType> findByItemTypeAndIsDeletedFalse(ItemType itemType);
}

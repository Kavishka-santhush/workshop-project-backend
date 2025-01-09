package com.omis.workshopManagementSystemOUSL.repository.type;

import com.omis.workshopManagementSystemOUSL.models.type.ItemSubType;
import com.omis.workshopManagementSystemOUSL.models.type.ItemType;

import java.util.List;
import java.util.Optional;

public interface ItemSubTypeRepository extends TypeRepository<ItemSubType> {
    List<ItemSubType> findByItemType(ItemType itemType);
    Optional<ItemSubType> findByTypeNameIgnoreCase(String normalizedCategoryName);
    List<ItemSubType> findByItemTypeAndIsDeletedFalse(ItemType itemType);
    List<ItemSubType> findAllByIsDeletedFalse();
}

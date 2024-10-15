package com.omis.workshopManagementSystemOUSL.repository;

import com.omis.workshopManagementSystemOUSL.models.category.ItemSubType;
import com.omis.workshopManagementSystemOUSL.models.category.ItemType;

import java.util.List;

public interface ItemSubTypeRepository extends CategoryRepository<ItemSubType>{
    List<ItemSubType> findByItemType(ItemType itemType);
}

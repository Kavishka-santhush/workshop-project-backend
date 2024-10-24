package com.omis.workshopManagementSystemOUSL.repository.type;

import com.omis.workshopManagementSystemOUSL.models.type.TypeSubType;
import com.omis.workshopManagementSystemOUSL.models.type.TypeType;

import java.util.List;
import java.util.Optional;

public interface TypeSubTypeRepository extends TypeRepository<TypeSubType> {
    List<TypeSubType> findByItemType(TypeType itemType);
    Optional<TypeSubType> findByTypeNameIgnoreCase(String normalizedCategoryName);
    List<TypeSubType> findByItemTypeAndIsDeletedFalse(TypeType itemType);
}

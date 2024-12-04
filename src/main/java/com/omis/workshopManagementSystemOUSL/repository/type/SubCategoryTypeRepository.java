package com.omis.workshopManagementSystemOUSL.repository.type;

import com.omis.workshopManagementSystemOUSL.models.type.SpecComponentType;
import com.omis.workshopManagementSystemOUSL.models.type.SubCategoryType;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface SubCategoryTypeRepository extends TypeRepository<SubCategoryType>{
    List<SubCategoryType> findBySpecComponentTypeAndIsDeletedFalse(SpecComponentType specComponentType);
    Optional<Object> findByTypeNameIgnoreCase(String normalizedNewCategoryName);
    Optional<Object> findByTypeNameIgnoreCaseAndSpecComponentTypeId(String typeName, Long specComponentTypeId);
    List<SubCategoryType> findBySpecComponentTypeIdAndTypeNameIgnoreCaseContaining(Long specComponentTypeId, String userInput, Pageable pageable);
}

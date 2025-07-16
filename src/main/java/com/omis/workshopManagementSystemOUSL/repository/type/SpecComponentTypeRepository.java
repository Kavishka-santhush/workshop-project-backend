//package com.omis.workshopManagementSystemOUSL.repository.type;
//
//import com.omis.workshopManagementSystemOUSL.models.type.SpecComponentType;
//import org.springframework.data.jpa.repository.Query;
//import org.springframework.data.repository.query.Param;
//
//import java.util.List;
//import java.util.Optional;
//
//public interface SpecComponentTypeRepository extends TypeRepository<SpecComponentType> {
//    List<SpecComponentType> findByIsDeletedFalse();
//
//    Optional<Object> findByTypeNameIgnoreCase(String normalizedNewCategoryName);
//
//
//    @Query("SELECT sct.id FROM SpecComponentType sct " + "JOIN sct.itemSubTypes ist " + "WHERE ist.id = :itemSubTypeId")
//    List<Long> findSpecComponentTypeIdsByItemSubTypeId(@Param("itemSubTypeId") Long itemSubTypeId);
//
//
//    @Query("SELECT COUNT(st) FROM SpecComponentType s JOIN s.itemSubTypes st WHERE s.id = :specComponentTypeId")
//    Integer findCountSpecComponentTypeId(@Param("specComponentTypeId") Long specComponentTypeId);
//
//}


package com.omis.workshopManagementSystemOUSL.repository.type;

import com.omis.workshopManagementSystemOUSL.models.type.SpecComponentType;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface SpecComponentTypeRepository extends TypeRepository<SpecComponentType> {
    List<SpecComponentType> findByIsDeletedFalse();

    Optional<SpecComponentType> findByTypeNameIgnoreCaseAndIsDeletedFalse(String typeName);

    @Query("SELECT sct.id FROM SpecComponentType sct JOIN sct.itemSubTypes ist WHERE ist.id = :itemSubTypeId")
    List<Long> findSpecComponentTypeIdsByItemSubTypeId(@Param("itemSubTypeId") Long itemSubTypeId);

    @Query("SELECT COUNT(st) FROM SpecComponentType s JOIN s.itemSubTypes st WHERE s.id = :specComponentTypeId")
    Integer findCountSpecComponentTypeId(@Param("specComponentTypeId") Long specComponentTypeId);
}
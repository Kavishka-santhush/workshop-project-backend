package com.omis.workshopManagementSystemOUSL.repository.specification;

import com.omis.workshopManagementSystemOUSL.models.specification.Specification;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface SpecificationRepository extends JpaRepository<Specification, Long>, JpaSpecificationExecutor<Specification> {
    List<Specification> findByIsDeletedFalse();
    List<Specification> findByItemNameIgnoreCaseContainingAndIsDeletedFalseAndItemSubTypeId(String userInput, long itemSubTypeId, Pageable pageable);
    Page<Specification> findAllByIsDeletedFalse(Pageable pageable);

    Page<Specification> findByItemNameIgnoreCaseContainingAndIsDeletedFalse(String userInput, Pageable pageable);

    Page<Specification> findAllByItemSubTypeIdInAndIsDeletedFalse(List<Long> itemSubType, Pageable pageable);

    Page<Specification> findAll(Specification spec, Pageable pageable);

    Page<Specification> findAllBySpecification(Specification spec, Pageable pageable);
}

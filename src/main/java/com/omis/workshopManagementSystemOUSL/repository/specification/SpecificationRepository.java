package com.omis.workshopManagementSystemOUSL.repository.specification;

import com.omis.workshopManagementSystemOUSL.models.specification.Specification;
import com.omis.workshopManagementSystemOUSL.models.supplier.Supplier;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface SpecificationRepository extends JpaRepository<Specification, Long> {
    List<Specification> findByIsDeletedFalse();
    List<Specification> findByItemNameIgnoreCaseContainingAndIsDeletedFalseAndItemSubTypeId(String userInput, long itemSubTypeId, Pageable pageable);
    Page<Specification> findAllByIsDeletedFalse(Pageable pageable);

    Page<Specification> findByItemNameIgnoreCaseContainingAndIsDeletedFalse(String userInput, Pageable pageable);
}

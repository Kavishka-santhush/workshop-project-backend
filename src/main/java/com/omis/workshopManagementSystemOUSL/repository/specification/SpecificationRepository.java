package com.omis.workshopManagementSystemOUSL.repository.specification;

import com.omis.workshopManagementSystemOUSL.models.specification.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface SpecificationRepository extends JpaRepository<Specification, Long> {
}

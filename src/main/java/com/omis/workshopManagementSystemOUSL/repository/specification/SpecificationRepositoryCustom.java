package com.omis.workshopManagementSystemOUSL.repository.specification;

import com.omis.workshopManagementSystemOUSL.models.specification.Specification;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface SpecificationRepositoryCustom {
    Page<Specification> getSpecificationsByFilters(
            String user_input,
            List<Long> itemTypeIds,
            List<Long> itemSubTypeIds,
            List<Boolean> isSerialNumberImportant,
            Pageable pageable);
}

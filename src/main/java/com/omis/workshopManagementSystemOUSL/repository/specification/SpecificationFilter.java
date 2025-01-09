package com.omis.workshopManagementSystemOUSL.repository.specification;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import org.springframework.data.jpa.domain.Specification;
import java.util.List;
import org.springframework.data.jpa.domain.Specification;

public class SpecificationFilter {

    public static Specification<Specification> withFilters(
            List<Long> itemTypeIds,
            List<Boolean> isSerialNumberImportant
    ) {
        return (Root<Specification> root, jakarta.persistence.criteria.CriteriaQuery<?> query, jakarta.persistence.criteria.CriteriaBuilder criteriaBuilder) -> {
            Predicate predicate = criteriaBuilder.conjunction(); // Start with a true condition

            if (itemTypeIds != null && !itemTypeIds.isEmpty()) {
                predicate = criteriaBuilder.and(
                        predicate,
                        root.get("itemSubTypeId").in(itemTypeIds) // "itemSubTypeId" is the field name in your entity
                );
            }

//            if (isSerialNumberImportant != null) {
//                predicate = criteriaBuilder.and(
//                        predicate,
//                        criteriaBuilder.equal(root.get("isSerialNumberImportant"), isSerialNumberImportant) // Adjust to correct field name
//                );
//            }

            // Add the condition to exclude deleted items
            predicate = criteriaBuilder.and(
                    predicate,
                    criteriaBuilder.equal(root.get("isDeleted"), false) // Assuming "isDeleted" is a field in your Specification entity
            );

            return predicate;
        };
    }
}



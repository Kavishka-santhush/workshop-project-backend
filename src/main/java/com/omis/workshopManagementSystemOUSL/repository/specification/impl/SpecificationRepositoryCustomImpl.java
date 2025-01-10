package com.omis.workshopManagementSystemOUSL.repository.specification.impl;

import com.omis.workshopManagementSystemOUSL.models.specification.Specification;
import com.omis.workshopManagementSystemOUSL.repository.specification.SpecificationRepositoryCustom;
import jakarta.persistence.EntityManager;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Repository
@Transactional
public class SpecificationRepositoryCustomImpl implements SpecificationRepositoryCustom {

    @Autowired
    private EntityManager entityManager;

    @Override
    public Page<Specification> getSpecificationsByFilters(
            String user_input,
            List<Long> itemTypeIds,
            List<Long> itemSubTypeIds,
            List<Boolean> isSerialNumberImportant,
            Pageable pageable) {

        if (pageable == null) {
            throw new IllegalArgumentException("Pageable parameter cannot be null.");
        }

        // Get CriteriaBuilder
        CriteriaBuilder criteriaBuilder = entityManager.getCriteriaBuilder();

        // Main query for fetching paginated Specifications
        CriteriaQuery<Specification> criteriaQuery = criteriaBuilder.createQuery(Specification.class);
        Root<Specification> specificationRoot = criteriaQuery.from(Specification.class);

        // Build predicates
        Predicate finalPredicate = buildPredicates(
                criteriaBuilder,
                specificationRoot,
                user_input,
                itemTypeIds,
                itemSubTypeIds,
                isSerialNumberImportant
        );

        // Apply predicates and sorting to the main query
        criteriaQuery.select(specificationRoot).where(finalPredicate);
        applySorting(criteriaQuery, specificationRoot, criteriaBuilder, pageable);

        // Fetch results with pagination
        List<Specification> specifications = entityManager.createQuery(criteriaQuery)
                .setFirstResult((int) pageable.getOffset())
                .setMaxResults(pageable.getPageSize())
                .getResultList();

        // Count query for total records
        Long totalCount = getTotalCount(criteriaBuilder, user_input, itemTypeIds, itemSubTypeIds, isSerialNumberImportant);

        // Return paginated results
        return new PageImpl<>(specifications, pageable, totalCount);
    }

    private Predicate buildPredicates(
            CriteriaBuilder criteriaBuilder,
            Root<Specification> specificationRoot,
            String user_input,
            List<Long> itemTypeIds,
            List<Long> itemSubTypeIds,
            List<Boolean> isSerialNumberImportant) {

        List<Predicate> predicates = new ArrayList<>();

        // Filter by itemTypeIds
        if (itemTypeIds != null && !itemTypeIds.isEmpty()) {
            predicates.add(specificationRoot.get("itemSubType").get("itemType").get("id").in(itemTypeIds));
        }

        // Filter by itemSubTypeIds
        if (itemSubTypeIds != null && !itemSubTypeIds.isEmpty()) {
            predicates.add(specificationRoot.get("itemSubType").get("id").in(itemSubTypeIds));
        }

        // Filter by isSerialNumberImportant
        if (isSerialNumberImportant != null && !isSerialNumberImportant.isEmpty()) {
            predicates.add(specificationRoot.get("isSerialNumberAvailable").in(isSerialNumberImportant));
        }

        // Filter by user_input (searching by itemName)
        if (user_input != null && !user_input.trim().isEmpty()) {
            predicates.add(criteriaBuilder.like(
                    criteriaBuilder.lower(specificationRoot.get("itemName")),
                    "%" + user_input.trim().toLowerCase() + "%"
            ));
        }

        // Exclude deleted records
        predicates.add(criteriaBuilder.isFalse(specificationRoot.get("isDeleted")));

        return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
    }

    private void applySorting(
            CriteriaQuery<Specification> criteriaQuery,
            Root<Specification> specificationRoot,
            CriteriaBuilder criteriaBuilder,
            Pageable pageable) {

        if (pageable.getSort().isSorted()) {
            pageable.getSort().forEach(order -> {
                if (order.isAscending()) {
                    criteriaQuery.orderBy(criteriaBuilder.asc(specificationRoot.get(order.getProperty())));
                } else {
                    criteriaQuery.orderBy(criteriaBuilder.desc(specificationRoot.get(order.getProperty())));
                }
            });
        }
    }

    private Long getTotalCount(
            CriteriaBuilder criteriaBuilder,
            String user_input,
            List<Long> itemTypeIds,
            List<Long> itemSubTypeIds,
            List<Boolean> isSerialNumberImportant) {

        CriteriaQuery<Long> countQuery = criteriaBuilder.createQuery(Long.class);
        Root<Specification> countRoot = countQuery.from(Specification.class);

        Predicate countPredicate = buildPredicates(
                criteriaBuilder,
                countRoot,
                user_input,
                itemTypeIds,
                itemSubTypeIds,
                isSerialNumberImportant
        );

        countQuery.select(criteriaBuilder.count(countRoot)).where(countPredicate);
        return entityManager.createQuery(countQuery).getSingleResult();
    }
}

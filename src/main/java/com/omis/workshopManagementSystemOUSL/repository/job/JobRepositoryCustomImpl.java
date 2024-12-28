package com.omis.workshopManagementSystemOUSL.repository.job;

import com.omis.workshopManagementSystemOUSL.models.job.Job;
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


import java.util.List;

@Repository
@Transactional
public class JobRepositoryCustomImpl implements JobRepositoryCustom {

    @Autowired
    private EntityManager entityManager;

    @Override
    public Page<Job> getAllJobsbyFilters(List<Integer> status, Integer departmentId, String sortDirection, Pageable pageable) {
        // Get the CriteriaBuilder from the EntityManager
        CriteriaBuilder criteriaBuilder = entityManager.getCriteriaBuilder();

        // Create the CriteriaQuery object for the Job entity
        CriteriaQuery<Job> criteriaQuery = criteriaBuilder.createQuery(Job.class);

        // Define the root of the query (the Job entity)
        Root<Job> jobRoot = criteriaQuery.from(Job.class);

        // List to hold predicates for the query conditions
        Predicate finalPredicate = criteriaBuilder.conjunction(); // Starts with a true condition

        // Add filter for statuses if provided
        if (status != null && !status.isEmpty()) {
            Predicate statusPredicate = jobRoot.get("currentStatus").get("id").in(status);
            finalPredicate = criteriaBuilder.and(finalPredicate, statusPredicate);
        }

        // Add filter for departmentId if provided
        if (departmentId != null) {
            Predicate departmentPredicate = criteriaBuilder.equal(jobRoot.get("createdPerson")
                    .get("department").get("departmentId"), departmentId);
            finalPredicate = criteriaBuilder.and(finalPredicate, departmentPredicate);
        }

        // Apply the filters to the query
        criteriaQuery.select(jobRoot).where(finalPredicate);

        // Sorting logic
        if (sortDirection == null || sortDirection.equalsIgnoreCase("desc")) {
            criteriaQuery.orderBy(criteriaBuilder.desc(jobRoot.get("createdDate")));
        } else if (sortDirection.equalsIgnoreCase("asc")) {
            criteriaQuery.orderBy(criteriaBuilder.asc(jobRoot.get("createdDate")));
        }

        // Apply pagination using Pageable
        List<Job> jobs = entityManager.createQuery(criteriaQuery)
                .setFirstResult((int) pageable.getOffset())  // Pagination offset
                .setMaxResults(pageable.getPageSize())      // Pagination size
                .getResultList();

        // Count the total number of matching records (for pagination metadata)
        CriteriaQuery<Long> countQuery = criteriaBuilder.createQuery(Long.class);
        Root<Job> countRoot = countQuery.from(Job.class);
        countQuery.select(criteriaBuilder.count(countRoot)).where(finalPredicate);
        Long totalCount = entityManager.createQuery(countQuery).getSingleResult();

        return new PageImpl<>(jobs, pageable, totalCount);
    }

    @Override
    public List<Job> getJobsAssignedToTechnicianWithFilter(List<Integer> status, Long  technicianId, String sortDirection) {

        // Get the CriteriaBuilder from the EntityManager
        CriteriaBuilder criteriaBuilder = entityManager.getCriteriaBuilder();

        // Create the CriteriaQuery object for the Job entity
        CriteriaQuery<Job> criteriaQuery = criteriaBuilder.createQuery(Job.class);

        // Define the root of the query (the Job entity)
        Root<Job> jobRoot = criteriaQuery.from(Job.class);

        // List to hold predicates for the query conditions
        Predicate finalPredicate = criteriaBuilder.conjunction(); // Starts with a true condition

        //always return jobs assigned to the specific (logged technician)
        // Filter for technician ID
        Predicate technicianPredicate = criteriaBuilder.equal(jobRoot.get("technician").get("userId"), technicianId);
        finalPredicate = criteriaBuilder.and(finalPredicate, technicianPredicate);


        // Add filter for statuses if provided
        if (status != null && !status.isEmpty()) {
            // Use the 'in' method to check if the StatusService is in the list of statuses
            Predicate statusPredicate = jobRoot.get("currentStatus").get("id").in(status);
            finalPredicate = criteriaBuilder.and(finalPredicate, statusPredicate);
        }


        // Apply the filters to the query
        criteriaQuery.select(jobRoot).where(finalPredicate);

        // Sort by createdDate, default is descending
        if (sortDirection == null || sortDirection.equalsIgnoreCase("desc")) {
            // Default to descending order
            criteriaQuery.orderBy(criteriaBuilder.desc(jobRoot.get("createdDate")));
        } else if (sortDirection.equalsIgnoreCase("asc")) {
            // Ascending order
            criteriaQuery.orderBy(criteriaBuilder.asc(jobRoot.get("createdDate")));
        }

        // Execute the query and return the result
        return entityManager.createQuery(criteriaQuery).getResultList();
    }
}

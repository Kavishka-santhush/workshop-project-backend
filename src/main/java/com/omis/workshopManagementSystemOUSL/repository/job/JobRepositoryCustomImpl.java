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


import java.time.LocalDateTime;
import java.util.List;

@Repository
@Transactional
public class JobRepositoryCustomImpl implements JobRepositoryCustom {

    @Autowired
    private EntityManager entityManager;

    @Override
    public Page<Job> getAllJobsbyFilters(List<Integer> status, Integer departmentId,
                                         String sortDirection, Pageable pageable,
                                         LocalDateTime startDate, LocalDateTime endDate) {
        // Get the CriteriaBuilder
        CriteriaBuilder criteriaBuilder = entityManager.getCriteriaBuilder();

        // Build the main query for fetching paginated jobs
        CriteriaQuery<Job> criteriaQuery = criteriaBuilder.createQuery(Job.class);
        Root<Job> jobRoot = criteriaQuery.from(Job.class);

        // Generate predicates for the main query
        Predicate finalPredicate = criteriaBuilder.conjunction();

        // Always exclude deleted jobs
        Predicate notDeletedPredicate = criteriaBuilder.isFalse(jobRoot.get("isDeleted"));
        finalPredicate = criteriaBuilder.and(finalPredicate, notDeletedPredicate);

        if (status != null && !status.isEmpty()) {
            Predicate statusPredicate = jobRoot.get("currentStatus").get("id").in(status);
            finalPredicate = criteriaBuilder.and(finalPredicate, statusPredicate);
        }

        if (departmentId != null) {
            Predicate departmentPredicate = criteriaBuilder.equal(
                    jobRoot.get("createdPerson").get("department").get("departmentId"), departmentId);
            finalPredicate = criteriaBuilder.and(finalPredicate, departmentPredicate);
        }

        // Add date range filter
        if (startDate != null && endDate != null) {
            Predicate dateRangePredicate = criteriaBuilder.between(jobRoot.get("createdDate"), startDate, endDate);
            finalPredicate = criteriaBuilder.and(finalPredicate, dateRangePredicate);
        } else if (startDate != null) {
            Predicate startDatePredicate = criteriaBuilder.greaterThanOrEqualTo(jobRoot.get("createdDate"), startDate);
            finalPredicate = criteriaBuilder.and(finalPredicate, startDatePredicate);
        } else if (endDate != null) {
            Predicate endDatePredicate = criteriaBuilder.lessThanOrEqualTo(jobRoot.get("createdDate"), endDate);
            finalPredicate = criteriaBuilder.and(finalPredicate, endDatePredicate);
        }

        // Apply the filters to the query
        criteriaQuery.select(jobRoot).where(finalPredicate);

        // Add sorting logic
        if (sortDirection == null || sortDirection.equalsIgnoreCase("desc")) {
            criteriaQuery.orderBy(criteriaBuilder.desc(jobRoot.get("createdDate")));
        } else if (sortDirection.equalsIgnoreCase("asc")) {
            criteriaQuery.orderBy(criteriaBuilder.asc(jobRoot.get("createdDate")));
        }

        // Fetch paginated results
        List<Job> jobs = entityManager.createQuery(criteriaQuery)
                .setFirstResult((int) pageable.getOffset())
                .setMaxResults(pageable.getPageSize())
                .getResultList();

        // Build the count query for total number of matching records
        CriteriaQuery<Long> countQuery = criteriaBuilder.createQuery(Long.class);
        Root<Job> countRoot = countQuery.from(Job.class);

        // Generate a new `finalPredicate` for the count query
        Predicate countPredicate = criteriaBuilder.conjunction();

        // Always exclude deleted jobs in the count query
        Predicate notDeletedCountPredicate = criteriaBuilder.isFalse(countRoot.get("isDeleted"));
        countPredicate = criteriaBuilder.and(countPredicate, notDeletedCountPredicate);

        if (status != null && !status.isEmpty()) {
            Predicate statusPredicate = countRoot.get("currentStatus").get("id").in(status);
            countPredicate = criteriaBuilder.and(countPredicate, statusPredicate);
        }

        if (departmentId != null) {
            Predicate departmentPredicate = criteriaBuilder.equal(
                    countRoot.get("createdPerson").get("department").get("departmentId"), departmentId);
            countPredicate = criteriaBuilder.and(countPredicate, departmentPredicate);
        }

        // Add date range filter to count query
        if (startDate != null && endDate != null) {
            Predicate dateRangePredicate = criteriaBuilder.between(countRoot.get("createdDate"), startDate, endDate);
            countPredicate = criteriaBuilder.and(countPredicate, dateRangePredicate);
        } else if (startDate != null) {
            Predicate startDatePredicate = criteriaBuilder.greaterThanOrEqualTo(countRoot.get("createdDate"), startDate);
            countPredicate = criteriaBuilder.and(countPredicate, startDatePredicate);
        } else if (endDate != null) {
            Predicate endDatePredicate = criteriaBuilder.lessThanOrEqualTo(countRoot.get("createdDate"), endDate);
            countPredicate = criteriaBuilder.and(countPredicate, endDatePredicate);
        }

        // Apply the filters to the count query
        countQuery.select(criteriaBuilder.count(countRoot)).where(countPredicate);

        // Get the total count of filtered records
        Long totalCount = entityManager.createQuery(countQuery).getSingleResult();

        // Return the paginated results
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

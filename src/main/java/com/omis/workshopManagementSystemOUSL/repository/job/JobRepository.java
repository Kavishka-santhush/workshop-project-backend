package com.omis.workshopManagementSystemOUSL.repository.job;

import com.omis.workshopManagementSystemOUSL.models.job.Job;
import com.omis.workshopManagementSystemOUSL.models.job.JobStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface JobRepository extends JpaRepository<Job, Long>,JobRepositoryCustom {
    List<Job> findByItem_SerialNo(String serialNo);

    List<Job> findByCreatedPersonUserId(Long userId);

    @Query("SELECT j FROM Job j WHERE j.createdPerson.department.departmentId = :departmentId")
    List<Job> findJobsByDepartmentId(@Param("departmentId") int departmentId);

    @Query("SELECT j FROM Job j WHERE j.createdPerson.department.departmentId = :departmentId AND j.currentStatus = :status")
    List<Job> findJobsByDepartmentIdAndCurrentStatus(@Param("departmentId") int departmentId, @Param("status") String status);


    @Query("SELECT j FROM Job j WHERE j.currentStatus IN :statuses")
    List<Job> findByCurrentStatusIn(@Param("statuses") List<String> statuses);

    //get all spare parts assigned to the job
    @Query("SELECT  js.id,i.serialNo,i.specification.itemName FROM JobSparePart js INNER JOIN  Job j ON js.jobId = j.jobId INNER JOIN Item i ON js.itemId = i.itemId WHERE j.jobId = :jobId")
    List<Object[]> findAllSparePartsByJobId(@Param("jobId") Long jobId);

    @Query("SELECT COUNT(j) FROM Job j")
    Long countAllJobs();

    @Query("SELECT j FROM Job j WHERE j.isDeleted = false")
    List<Job> findAllActiveJobs();

    @Query("SELECT js FROM JobStatus js WHERE js.jobId.jobId = :jobId")
    List<JobStatus> findJobStatusByJobId(@Param("jobId") Long jobId);

    @Modifying
    @Query("UPDATE Job j  SET j.remarks = :remarks WHERE j.jobId = :jobId")
    void updateRemarks(@Param("jobId") Long jobId, @Param("remarks") String remarks);

}

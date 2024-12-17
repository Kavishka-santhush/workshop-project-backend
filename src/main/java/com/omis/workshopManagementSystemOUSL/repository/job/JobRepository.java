package com.omis.workshopManagementSystemOUSL.repository.job;

import com.omis.workshopManagementSystemOUSL.models.job.Job;
import com.omis.workshopManagementSystemOUSL.models.job.JobSparePart;
import com.omis.workshopManagementSystemOUSL.payload.response.item.ItemShortDetailsDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface JobRepository extends JpaRepository<Job, Long>,JobRepositoryCustom {
    List<Job> findByItem_SerialNo(String serialNo);

    List<Job> findByCreatedPersonUserId(Long userId);

    @Query("SELECT j FROM Job j WHERE j.createdPerson.department.departmentId = :departmentId")
    List<Job> findJobsByDepartmentId(@Param("departmentId") int departmentId);

    @Query("SELECT j FROM Job j WHERE j.createdPerson.department.departmentId = :departmentId AND j.currentStatus = :status")
    List<Job> findJobsByDepartmentIdAndCurrentStatus(@Param("departmentId") int departmentId, @Param("status") String status);

    List<Job> findJobByCurrentStatus(String status);

    @Query("SELECT j FROM Job j WHERE j.currentStatus IN :statuses")
    List<Job> findByCurrentStatusIn(@Param("statuses") List<String> statuses);

    //get all spare parts assigned to the job
    @Query("SELECT  i.serialNo , i.itemName  FROM JobSparePart js INNER JOIN  Job j ON js.jobId = j.jobId INNER JOIN Item i ON js.itemId = i.itemId WHERE j.jobId = :jobId")
    List<Object[]> findAllSparePartsByJobId(@Param("jobId") Long jobId);

}

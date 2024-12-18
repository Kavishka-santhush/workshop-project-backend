package com.omis.workshopManagementSystemOUSL.repository.job;

import com.omis.workshopManagementSystemOUSL.models.job.Job;
import com.omis.workshopManagementSystemOUSL.models.job.JobSparePart;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface JobSparePartsRepository extends JpaRepository<JobSparePart,Long> {

    @Query("SELECT sp FROM JobSparePart sp WHERE sp.id =:jobId")
    List<JobSparePart> findAllSparePartsByJobId(Long jobId);
}

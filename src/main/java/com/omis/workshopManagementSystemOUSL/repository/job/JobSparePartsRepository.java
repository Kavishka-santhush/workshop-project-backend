package com.omis.workshopManagementSystemOUSL.repository.job;

import com.omis.workshopManagementSystemOUSL.models.job.JobSparePart;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JobSparePartsRepository extends JpaRepository<JobSparePart,Long> {
}

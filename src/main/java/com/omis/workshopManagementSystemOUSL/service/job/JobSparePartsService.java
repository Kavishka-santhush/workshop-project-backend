package com.omis.workshopManagementSystemOUSL.service.job;

import com.omis.workshopManagementSystemOUSL.models.job.JobSparePart;

import java.util.List;

public interface JobSparePartsService {

    List<JobSparePart> addSpareParts(List<JobSparePart> spareParts);
    List<JobSparePart> getAllSparePartsByJobId(Long jobId);
    String deleteSparePartsByJobId(Long jobId);
}

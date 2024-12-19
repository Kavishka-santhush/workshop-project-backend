package com.omis.workshopManagementSystemOUSL.service.job.impl;

import com.omis.workshopManagementSystemOUSL.models.job.JobSparePart;
import com.omis.workshopManagementSystemOUSL.repository.job.JobSparePartsRepository;
import com.omis.workshopManagementSystemOUSL.service.job.JobSparePartsService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
@Transactional
public class JobSparePartsServicImple implements JobSparePartsService {

    @Autowired
    JobSparePartsRepository jobSparePartsRepository;

    @Override
    public List<JobSparePart> addSpareParts(List<JobSparePart> jobSparePart) {
        return jobSparePartsRepository.saveAll(jobSparePart);
    }

    @Override
    public List<JobSparePart> getAllSparePartsByJobId(Long jobId) {
        return jobSparePartsRepository.findAllById(Collections.singleton(jobId));
    }

    @Override
    public String deleteSparePartsByJobId(Long id) {
        if (jobSparePartsRepository.existsById(id)) {
            jobSparePartsRepository.deleteById(id);
            return "success";
        }
        return "not found";
    }
}



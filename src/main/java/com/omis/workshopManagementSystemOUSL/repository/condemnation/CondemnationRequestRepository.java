package com.omis.workshopManagementSystemOUSL.repository.condemnation;

import com.omis.workshopManagementSystemOUSL.models.condemnation.CondemnationRequest;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CondemnationRequestRepository extends JpaRepository<CondemnationRequest, Long> {
    List<CondemnationRequest> findByJobJobId(Long jobId);
}

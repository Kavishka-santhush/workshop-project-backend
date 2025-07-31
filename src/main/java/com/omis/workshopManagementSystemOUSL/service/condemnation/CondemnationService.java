package com.omis.workshopManagementSystemOUSL.service.condemnation;

import com.omis.workshopManagementSystemOUSL.models.condemnation.CondemnationRequest;

import java.util.List;

public interface CondemnationService {
    CondemnationRequest createRequest(Long jobId, String message, Long requestedBy);

    CondemnationRequest approveRequest(Long requestId);

    CondemnationRequest rejectRequest(Long requestId);

    List<CondemnationRequest> getRequestsByJob(Long jobId);
}

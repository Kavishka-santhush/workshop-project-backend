package com.omis.workshopManagementSystemOUSL.service.Status;


import com.omis.workshopManagementSystemOUSL.models.status.Status;
import com.omis.workshopManagementSystemOUSL.payload.response.job_responce.AcknowledgementDTO;

import java.util.List;

public interface StatusService {

    List<Status> getStatusAccordingToRole();

    AcknowledgementDTO getAcknowledgementDetails(Long jobRefNo);

    String cancelAcknowledgement(Long jobRefNo);
}

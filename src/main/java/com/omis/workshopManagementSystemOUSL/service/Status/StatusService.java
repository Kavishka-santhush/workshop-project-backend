package com.omis.workshopManagementSystemOUSL.service.Status;


import com.omis.workshopManagementSystemOUSL.models.status.Status;

import java.util.List;

public interface StatusService {

    List<Status> getStatusAccordingToRole();
}

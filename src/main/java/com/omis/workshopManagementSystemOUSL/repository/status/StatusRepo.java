package com.omis.workshopManagementSystemOUSL.repository.status;

import com.omis.workshopManagementSystemOUSL.models.status.EStatus;
import com.omis.workshopManagementSystemOUSL.models.status.Status;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface StatusRepo extends JpaRepository<Status, Integer> {
    List<Status> findAllByStatusIn(List<EStatus> statuses);
    Status findStatusByStatus(EStatus status);


}

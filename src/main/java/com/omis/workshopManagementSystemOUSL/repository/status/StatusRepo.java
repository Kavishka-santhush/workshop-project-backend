package com.omis.workshopManagementSystemOUSL.repository.status;

import com.omis.workshopManagementSystemOUSL.models.status.EStatus;
import com.omis.workshopManagementSystemOUSL.models.status.Status;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface StatusRepo extends JpaRepository<Status, Integer> {
    List<Status> findAllByStatusIn(List<EStatus> statuses);
    Status findStatusByStatus(EStatus status);




}

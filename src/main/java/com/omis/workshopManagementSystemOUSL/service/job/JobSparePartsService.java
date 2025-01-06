package com.omis.workshopManagementSystemOUSL.service.job;

import com.omis.workshopManagementSystemOUSL.models.item.Item;
import com.omis.workshopManagementSystemOUSL.models.job.JobSparePart;
import com.omis.workshopManagementSystemOUSL.payload.response.item_creation_response.ItemResponseDTO;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface JobSparePartsService {

    List<JobSparePart> addSpareParts(List<JobSparePart> spareParts);
    List<JobSparePart> getAllSparePartsByJobId(Long jobId);
    String deleteSparePartsByJobId(Long jobId);
    List<ItemResponseDTO> searchNonInventoryItemBySerialNo(String serialNo);


}

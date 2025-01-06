package com.omis.workshopManagementSystemOUSL.repository.job;

import com.omis.workshopManagementSystemOUSL.models.item.Item;
import com.omis.workshopManagementSystemOUSL.models.job.Job;
import com.omis.workshopManagementSystemOUSL.models.job.JobSparePart;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface JobSparePartsRepository extends JpaRepository<JobSparePart,Long> {

    @Query("SELECT sp FROM JobSparePart sp WHERE sp.id =:jobId")
    List<JobSparePart> findAllSparePartsByJobId(Long jobId);

    @Query("SELECT i FROM Item i WHERE LOWER(i.serialNo) LIKE LOWER(CONCAT(:serialNo, '%')) AND i.status = true AND i.isDeleted = false AND i.invoiceItem.invoice.invoiceType.typeName = 'Non-Inventory'")
    List<Item> SearchNonInventoryItemBySerialNo(@Param("serialNo") String serialNo);
}

package com.omis.workshopManagementSystemOUSL.repository.item;

import com.omis.workshopManagementSystemOUSL.models.invoice.InvoiceItem;
import com.omis.workshopManagementSystemOUSL.models.item.Item;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ItemRepository extends JpaRepository<Item, Long> {
    Optional<Item> findBySerialNo(String serialNo);

    @Query("SELECT i FROM Item i WHERE LOWER(i.serialNo) LIKE LOWER(CONCAT(:serialNo, '%')) AND i.status = true AND i.isDeleted = false AND i.invoiceItem.invoice.invoiceType.typeName = 'Inventory'")
    List<Item> SearchInventoryItemBySerialNo(@Param("serialNo") String serialNo);


    List<Item> findAllByInvoiceItem(InvoiceItem invoiceItem);
    List<Item> findAllByInvoiceItemAndIsDeletedFalse(InvoiceItem referenceById);
}

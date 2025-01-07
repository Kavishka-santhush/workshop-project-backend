package com.omis.workshopManagementSystemOUSL.repository.item;

import com.omis.workshopManagementSystemOUSL.models.invoice.InvoiceItem;
import com.omis.workshopManagementSystemOUSL.models.item.Item;
import com.omis.workshopManagementSystemOUSL.models.user.User;
import com.omis.workshopManagementSystemOUSL.payload.response.item_creation_response.ItemResponseDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Repository
public interface ItemRepository extends JpaRepository<Item, Long> {
    Optional<Item> findBySerialNo(String serialNo);

    List<Item> findBySerialNoContainingIgnoreCase(String name);
    List<Item> findAllByInvoiceItem(InvoiceItem invoiceItem);
    List<Item> findAllByInvoiceItemAndIsDeletedFalse(InvoiceItem referenceById);
}

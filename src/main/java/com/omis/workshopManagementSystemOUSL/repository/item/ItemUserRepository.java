package com.omis.workshopManagementSystemOUSL.repository.item;

import com.omis.workshopManagementSystemOUSL.models.ItemUser.ItemUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ItemUserRepository extends JpaRepository<ItemUser, Long> {

    @Query("SELECT iu FROM ItemUser iu WHERE iu.item.itemId = :itemId AND iu.currentRecord = 1")
    Optional<ItemUser> findCurrentByItemId(@Param("itemId") Long itemId);
}
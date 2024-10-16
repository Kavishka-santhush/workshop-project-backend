package com.omis.workshopManagementSystemOUSL.repository;

import com.omis.workshopManagementSystemOUSL.models.category.Category;
import com.omis.workshopManagementSystemOUSL.models.category.ItemSubType;
import com.omis.workshopManagementSystemOUSL.models.category.ItemType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CategoryRepository<T extends Category> extends JpaRepository<T, Long> {
}
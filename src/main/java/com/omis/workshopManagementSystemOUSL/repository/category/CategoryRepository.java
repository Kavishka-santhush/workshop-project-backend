package com.omis.workshopManagementSystemOUSL.repository.category;

import com.omis.workshopManagementSystemOUSL.models.category.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository<T extends Category> extends JpaRepository<T, Long> {
}
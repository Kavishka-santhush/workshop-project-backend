package com.omis.workshopManagementSystemOUSL.repository.type;

import com.omis.workshopManagementSystemOUSL.models.type.Type;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TypeRepository<T extends Type> extends JpaRepository<T, Long> {
}
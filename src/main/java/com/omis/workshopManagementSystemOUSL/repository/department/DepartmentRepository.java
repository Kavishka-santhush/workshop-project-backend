package com.omis.workshopManagementSystemOUSL.repository.department;

import com.omis.workshopManagementSystemOUSL.models.department.Department;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface DepartmentRepository extends JpaRepository<Department, Integer> {
}

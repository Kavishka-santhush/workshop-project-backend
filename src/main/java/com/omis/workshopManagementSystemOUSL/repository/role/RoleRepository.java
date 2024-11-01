package com.omis.workshopManagementSystemOUSL.repository.role;

import com.omis.workshopManagementSystemOUSL.models.role.ERole;
import com.omis.workshopManagementSystemOUSL.models.role.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Long> {
    Optional<Role> findByName(ERole name);

}

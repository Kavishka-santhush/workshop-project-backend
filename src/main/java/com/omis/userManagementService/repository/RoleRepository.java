package com.omis.userManagementService.repository;

import com.omis.userManagementService.models.Role;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RoleRepository extends JpaRepository<Role, Long> {
    Role findByRolenameAndActive(String roleName,Boolean b);
    List<Role> findAllByActive (boolean b,Sort sort);
    Role findByRolenameContainingIgnoreCaseAndActive(String roleName,Boolean b);
}
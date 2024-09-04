package com.omis.userManagementService.repository;

import com.omis.userManagementService.models.Role;
import com.omis.userManagementService.models.Roleroute;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface RolerouteRepository extends JpaRepository<Roleroute, Long> {
    List<Roleroute> findRolerouteByRoleIdAndActive(Optional<Role> role, Boolean b);

//    When it gets only parents, it will create routes, but since there are no children, it will automatically activate false.
    List<Roleroute> findRolerouteByRoleId_IdAndRouteId_IsParentFalse(Long roleId);
    List<Roleroute> findRolerouteByRoleId_Id(Long roleId, Sort sort);

    Optional<Roleroute> findRolerouteByRouteId_IdAndRoleId_id(Long routeId,Long roleId);

    List<Roleroute> findRolerouteByRouteId_ParentId(Long parentId);

    void deleteAllByRoleId_Id(Long roleId);

}
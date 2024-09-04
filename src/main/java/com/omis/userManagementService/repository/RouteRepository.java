package com.omis.userManagementService.repository;

import com.omis.userManagementService.models.Category;
import com.omis.userManagementService.models.Route;
import com.omis.userManagementService.payload.request.RouteDTO;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface RouteRepository extends JpaRepository<Route, Long> {
    Optional<Route> findById(Long id);

    List<Route> findAllByActiveAndIsParent(boolean active, boolean isParent, Sort sort);

    @Query(value = "SELECT id, label, category_id, categoryname FROM get_filtered_routes(:role_id)", nativeQuery = true)
    List<Object[]> getFilteredRoutes(@Param("role_id") Long roleId);

    boolean existsByParentId(Long parentId);

    List<Route> getAllByParentId(Long parentId);
}



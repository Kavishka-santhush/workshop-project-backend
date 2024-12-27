package com.omis.workshopManagementSystemOUSL.repository.user;

import com.omis.workshopManagementSystemOUSL.models.user.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    List<User> findByUserNameContainingIgnoreCase(String name);

    Optional<User> findByUserName(String username);

    Boolean existsByUserName(String username);

    Boolean existsByEmail(String email);

    Optional<User> findByRoles_Id(int roleId);

    @Query("SELECT u.department.departmentId FROM User u WHERE u.userId = :userId")
    Integer findDepartmentIdByUserId(@Param("userId") Long userId);


    @Query("SELECT u FROM User u INNER JOIN u.roles r WHERE r.id = 2 AND u.userName LIKE %:searchTerm%")
    List<User> findUsersByRoleAndUsername(@Param("searchTerm") String searchTerm);

    @Query("SELECT u FROM User u INNER JOIN u.roles r WHERE r.id = :roleId AND u.userName LIKE %:searchTerm%")
    List<User> findUsersByRoleIdAndUsername(@Param("roleId") int roleId, @Param("searchTerm") String searchTerm);

    //get phone number of the user
    @Query("SELECT u.phoneNo FROM User u WHERE u.userId = :userId")
    String findPhoneNoByUserId(@Param("userId") Long userId);

    //get extension number of the user
    @Query("SELECT u.extensionNo FROM User u WHERE u.userId = :userId")
    String findExtensionNoByUserId(@Param("userId") Long userId);

    //update phone number of the user
    @Modifying
    @Query("UPDATE User u SET u.phoneNo = :phoneNo WHERE u.userId = :userId")
    void updatePhoneNoByUserId(@Param("phoneNo") String phoneNo, @Param("userId") Long userId);



}





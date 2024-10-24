package com.omis.workshopManagementSystemOUSL.repository.user;

import com.omis.workshopManagementSystemOUSL.models.user.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<User, Long>{
    List<User> findByUserNameContainingIgnoreCase(String name);

}

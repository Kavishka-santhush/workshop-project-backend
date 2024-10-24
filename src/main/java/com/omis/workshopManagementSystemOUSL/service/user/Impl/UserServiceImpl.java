package com.omis.workshopManagementSystemOUSL.service.user.Impl;

import com.omis.workshopManagementSystemOUSL.models.user.User;
import com.omis.workshopManagementSystemOUSL.repository.user.UserRepository;
import com.omis.workshopManagementSystemOUSL.service.user.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    UserRepository userRepository;

    @Override
    public List<User> findByFullNameContainingIgnoreCase(String fullName) {
        return userRepository.findByUserNameContainingIgnoreCase(fullName);
    }
}

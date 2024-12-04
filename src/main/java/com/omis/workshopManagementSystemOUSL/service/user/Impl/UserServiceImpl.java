package com.omis.workshopManagementSystemOUSL.service.user.Impl;

import com.omis.workshopManagementSystemOUSL.models.user.User;
import com.omis.workshopManagementSystemOUSL.repository.user.UserRepository;
import com.omis.workshopManagementSystemOUSL.security.services.UserDetailsImpl;
import com.omis.workshopManagementSystemOUSL.service.user.UserService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class UserServiceImpl implements UserService {

    @Autowired
    UserRepository userRepository;

    @Override
    public List<User> findByFullNameContainingIgnoreCase(String fullName) {
        return userRepository.findByUserNameContainingIgnoreCase(fullName);
    }

    @Override
    public String getUserRole() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();
        return userDetails.getAuthorities().toString();
    }

    @Override
    public List<User> searchUserByUserNameAndRoleId(String userName, int roleId) {
        return userRepository.findUsersByRoleIdAndUsername(roleId, userName);
    }

    @Override
    public String getUserPhoneNumber() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();
        return userRepository.findPhoneNoByUserId(userDetails.getId());
    }

    @Override
    public int updateUserPhoneNumber(String phoneNumber) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();
        try {
            userRepository.updatePhoneNoByUserId(phoneNumber, userDetails.getId());
            return 1;
        } catch (Exception e) {
            throw new RuntimeException("Failed to update phone number.", e);
        }

    }


}

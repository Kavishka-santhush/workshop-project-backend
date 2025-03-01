package com.omis.workshopManagementSystemOUSL.service.user.Impl;

import com.omis.workshopManagementSystemOUSL.models.user.User;
import com.omis.workshopManagementSystemOUSL.payload.response.user_responce.UserDetailsFullDTO;
import com.omis.workshopManagementSystemOUSL.repository.user.UserRepository;
import com.omis.workshopManagementSystemOUSL.security.services.UserDetailsImpl;
import com.omis.workshopManagementSystemOUSL.service.user.UserService;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@Transactional
public class UserServiceImpl implements UserService {

    @Autowired
    UserRepository userRepository;
    @Autowired
    private UserService userService;

    @Override
    public List<User> findByFullNameContainingIgnoreCase(String fullName) {
        return userRepository.findByUserNameContainingIgnoreCase(fullName);
    }

    @Override
    public String getUserRole() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();

        // Extract role names and join them
        String roles = userDetails.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority) // Get the role name
                .collect(Collectors.joining(", ")); // Join with comma

        return roles;
    }

    @Override
    public List<User> searchUserByUserNameAndRoleId(String userName, int roleId) {
        return userRepository.findUsersByRoleIdAndUsername(roleId, userName);
    }

    @Override
    public String getUserPhoneNumberByUserId(Long userId) {
        return userRepository.findPhoneNoByUserId(userId);
    }

    @Override
    public String getUserExtensionNumberByUserId(Long userId) {
        return userRepository.findExtensionNoByUserId(userId);
    }

    @Override
    public UserDetailsFullDTO getUserDetails() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();
        Long userId = userDetails.getId();
        User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found."));

        UserDetailsFullDTO userDetailsFullDTO = new UserDetailsFullDTO();

        userDetailsFullDTO.setFullName(user.getFullName());
        userDetailsFullDTO.setEmail(user.getEmail());
        userDetailsFullDTO.setDepartment(user.getDepartment().getDepartmentName());

        userDetailsFullDTO.setRole(userService.getUserRole());

        userDetailsFullDTO.setPhone(user.getPhoneNo());
        userDetailsFullDTO.setExtensionNo(user.getExtensionNo());

        return userDetailsFullDTO;
    }

    @Override
    public int updateUserPhoneNumber(String phoneNumber, Long UserId) {
        try {
            userRepository.updatePhoneNoByUserId(phoneNumber, UserId);
            return 1;
        } catch (Exception e) {
            throw new RuntimeException("Failed to update phone number.", e);
        }

    }


}

package com.omis.workshopManagementSystemOUSL.service.user;

import com.omis.workshopManagementSystemOUSL.models.user.User;
import com.omis.workshopManagementSystemOUSL.payload.response.user_responce.UserDetailsFullDTO;

import java.util.List;


public interface UserService {
    List<User> findByFullNameContainingIgnoreCase(String fullName);

    String getUserRole();

    List<User> searchUserByUserNameAndRoleId(String userName, int roleId);

    String getUserPhoneNumberByUserId(Long userId);

    int updateUserPhoneNumber(String phoneNumber,Long userId);

    String getUserExtensionNumberByUserId(Long userId);

    UserDetailsFullDTO getUserDetails();
}

package com.omis.workshopManagementSystemOUSL.payload.response.user_responce;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserDetailsFullDTO {
    private Long userId;
    String fullName;
    String role;
    String department;
    String phone;
    String email;
    String extensionNo;
}

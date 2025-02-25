package com.omis.workshopManagementSystemOUSL.payload.response.user_responce;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class userDetailsShortDTO {
    String fullName;
    String role;
    String department;
    String phone;
}

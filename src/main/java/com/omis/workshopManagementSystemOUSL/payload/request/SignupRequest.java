package com.omis.workshopManagementSystemOUSL.payload.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.omis.workshopManagementSystemOUSL.models.department.Department;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Set;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class SignupRequest {
  @NotBlank
  @Size(min = 3, max = 20)
  private String username;

  @NotBlank
  @Size(max = 50)
  @Email
  private String email;

  private Set<String> role;

  private int departmentId;

  private String phoneNumber;

  private String extensionNumber;

  @NotBlank
  @JsonProperty("full_name")
  private String fullName;

  @NotBlank
  @Size(min = 6, max = 40)
  private String password;

}

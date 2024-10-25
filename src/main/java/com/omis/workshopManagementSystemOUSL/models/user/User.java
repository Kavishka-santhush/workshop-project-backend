package com.omis.workshopManagementSystemOUSL.models.user;

import jakarta.persistence.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_id")
    private Long userId;

    @Column(name = "user_name")
    private String userName;

    @Column(name = "email")
    private String email;

    @Column(name = "phone_number")
    private String contactNumber;

    @Column(name = "extension_number")
    private String extensionNumber;

    @Column(name = "full_name")
    private String fullName;
}

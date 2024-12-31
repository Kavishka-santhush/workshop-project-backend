package com.omis.workshopManagementSystemOUSL.models.department;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.omis.workshopManagementSystemOUSL.models.user.User;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Data
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "departments")
@Entity
public class Department {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "department_id")
    int departmentId;

    @Column(name = "department_name")
    String departmentName;

}

package com.omis.workshopManagementSystemOUSL.models.type;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "role_type")
public class RoleType extends Type {
}

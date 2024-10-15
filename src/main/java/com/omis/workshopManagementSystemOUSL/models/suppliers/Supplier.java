package com.omis.workshopManagementSystemOUSL.models.suppliers;

import com.omis.workshopManagementSystemOUSL.models.auditor_entity.AuditorEntity;
import jakarta.persistence.*;
import lombok.*;
//import javax.persistence.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Getter
@Setter
@Table(name = "suppliers")
public class Supplier extends AuditorEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "supplier_name")
    private String supplierName;

    @Column(name = "supplier_address")
    private String supplierAddress;

    @Column(name = "contact_number")
    private String contactNumber;

    @Column(name = "email_address")
    private String emailAddress;
}

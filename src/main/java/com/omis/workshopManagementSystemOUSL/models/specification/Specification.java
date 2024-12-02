package com.omis.workshopManagementSystemOUSL.models.specification;

import com.omis.workshopManagementSystemOUSL.models.type.ItemSubType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "specification")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Specification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "specification_id")
    private Long id;

    private String itemname;
    private String specification;
    private boolean isserialnumberavailable;

    @ManyToOne
    @JoinColumn(name = "item_sub_type_id", nullable = false)  // Update to correct foreign key name
    private ItemSubType itemSubType;
}

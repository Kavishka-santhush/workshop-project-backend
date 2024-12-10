package com.omis.workshopManagementSystemOUSL.models.specification;

import com.omis.workshopManagementSystemOUSL.models.auditor_entity.AuditorEntity;
import com.omis.workshopManagementSystemOUSL.models.type.ItemSubType;
import com.omis.workshopManagementSystemOUSL.utils.converters.ListSpecificationJsonConverter.ListSpecificationJsonConverter;
import com.omis.workshopManagementSystemOUSL.utils.converters.ListSpecificationJsonConverter.SpecificationEntry;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "specification")
public class Specification extends AuditorEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "specification_id")
    private Long id;

    @Column(name = "item_name")
    private String itemName;

    @Column(name = "is_serial_number_available")
    private boolean isSerialNumberAvailable;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "item_sub_type_id", nullable = false)
    private ItemSubType itemSubType;

//    @ElementCollection // Marks the list as embeddable
//    @CollectionTable(name = "specification_entry", // Join table for SpecificationEntry
//            joinColumns = @JoinColumn(name = "specification_id"))
//    private List<SpecificationEntry> specification;

    @Column(name = "specification", columnDefinition = "json")
    @Convert(converter = ListSpecificationJsonConverter.class)
    private List<SpecificationEntry> specification;


}

package com.omis.workshopManagementSystemOUSL.models.type;

import com.omis.workshopManagementSystemOUSL.utils.converters.ListIntegerJsonConverter.ListIntegerJsonConverter;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "item_sub_type")
public class ItemSubType extends Type {

    @ManyToOne
    @JoinColumn(name = "item_type_id")
    private ItemType itemType;

    @ManyToMany(cascade = {CascadeType.DETACH, CascadeType.MERGE, CascadeType.PERSIST, CascadeType.REFRESH})
    @JoinTable(
            name = "spec_template",  // Join table name
            joinColumns = @JoinColumn(name = "item_sub_type_id"),  // Foreign key in join table
            inverseJoinColumns = @JoinColumn(name = "spec_component_type_id")  // Foreign key for the other entity
    )
    private List<SpecComponentType> specComponentTypes = new ArrayList<>();

    @Column(name = "naming_logic", columnDefinition = "json")
    @Convert(converter = ListIntegerJsonConverter.class)
    private List<Integer> namingLogic;

    @Column(name = "spec_component_order", columnDefinition = "json")
    @Convert(converter = ListIntegerJsonConverter.class)
    private List<Integer> specComponentOrder;

}


package com.omis.workshopManagementSystemOUSL.models.category;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@Entity
@Table(name = "spec_component_type")
public class SpecComponentType extends Category {

    @ManyToMany
    @JoinTable(
            name = "spec_component_type_item_sub_type",  // Join table name
            joinColumns = @JoinColumn(name = "spec_component_type_id"),  // Foreign key in join table
            inverseJoinColumns = @JoinColumn(name = "item_sub_type_id")  // Foreign key for the other entity
    )
    private Set<ItemSubType> itemSubTypes = new HashSet<>();
}


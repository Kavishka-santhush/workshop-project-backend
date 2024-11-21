package com.omis.workshopManagementSystemOUSL.models.type;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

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
    // Specify the owning side
    private List<SpecComponentType> specComponentTypes = new ArrayList<>();
}


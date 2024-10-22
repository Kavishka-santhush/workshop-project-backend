package com.omis.workshopManagementSystemOUSL.models.category;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@Entity
@Table(name = "item_sub_type")
public class ItemSubType extends Category {

    @ManyToOne
    @JoinColumn(name = "item_type_id")
    private ItemType itemType;

    @ManyToMany(mappedBy = "itemSubTypes")  // Specify the owning side
    private Set<SpecComponentType> specComponentTypes = new HashSet<>();
}


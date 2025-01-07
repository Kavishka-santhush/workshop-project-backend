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
@Table(name = "spec_component_type")
public class SpecComponentType extends Type {

    @OneToMany(mappedBy = "specComponentType", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<SubCategoryType> subCategoryTypes;

    @ManyToMany(cascade = {CascadeType.DETACH, CascadeType.MERGE, CascadeType.PERSIST, CascadeType.REFRESH})
    @JoinTable(
            name = "spec_template",  // Join table name
            joinColumns = @JoinColumn(name = "spec_component_type_id"),  // Foreign key in join table
            inverseJoinColumns = @JoinColumn(name = "item_sub_type_id")  // Foreign key for the other entity
    )
    private List<ItemSubType> itemSubTypes = new ArrayList<>();

    @Column(name = "naming_postfix")
    private String namingPostfix;

}


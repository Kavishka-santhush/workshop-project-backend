package com.omis.workshopManagementSystemOUSL.models.type;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "sub_category_type")
public class SubCategoryType extends Type {
    @ManyToOne
    @JoinColumn(name = "spec_component_type_id")
    private SpecComponentType specComponentType;
}

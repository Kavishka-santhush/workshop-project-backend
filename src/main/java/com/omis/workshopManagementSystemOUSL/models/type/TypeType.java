package com.omis.workshopManagementSystemOUSL.models.type;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "item_type")
public class TypeType extends Type {

    @OneToMany(mappedBy = "itemType", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<TypeSubType> itemSubTypes;
}

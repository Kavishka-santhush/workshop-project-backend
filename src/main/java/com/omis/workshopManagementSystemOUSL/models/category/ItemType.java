package com.omis.workshopManagementSystemOUSL.models.category;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "item_type")
public class ItemType extends Category {

    @OneToMany(mappedBy = "itemType", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<ItemSubType> itemSubTypes;
}

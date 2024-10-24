package com.omis.workshopManagementSystemOUSL.models.category;

import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "item_sub_type")
public class ItemSubType extends Category {

    @ManyToOne
    @JoinColumn(name = "item_type_id")  // This column will hold the foreign key
    private ItemType itemType;
}

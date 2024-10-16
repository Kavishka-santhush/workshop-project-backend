package com.omis.workshopManagementSystemOUSL.models.category;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "itemSubType")
public class ItemSubType extends Category{

}

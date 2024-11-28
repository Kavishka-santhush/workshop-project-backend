package com.omis.workshopManagementSystemOUSL.models.type;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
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
    private List<SpecComponentType> specComponentTypes = new ArrayList<>();

    @Lob // Use Lob for large JSON data
    @Column(name = "naming_logic", columnDefinition = "json") // Specify column as JSON
    private String namingLogic; // Store JSON as a String

    public List<Number> getNamingLogic() throws JsonProcessingException {
        ObjectMapper objectMapper = new ObjectMapper();
        List<Number> namingLogicList = objectMapper.readValue(namingLogic, List.class);
        return namingLogicList;
    }
}


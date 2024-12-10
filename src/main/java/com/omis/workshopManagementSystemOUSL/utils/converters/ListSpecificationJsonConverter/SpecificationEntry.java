package com.omis.workshopManagementSystemOUSL.utils.converters.ListSpecificationJsonConverter;

import com.fasterxml.jackson.annotation.JsonSetter;
import com.fasterxml.jackson.annotation.Nulls;
import com.omis.workshopManagementSystemOUSL.models.type.SpecComponentType;
import com.omis.workshopManagementSystemOUSL.models.type.SubCategoryType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

//@Getter
//@Setter
//@Embeddable
//public class SpecificationEntry {
//
//    @ManyToOne(fetch = FetchType.LAZY) // Lazy fetch SpecComponentType
//    @JoinColumn(name = "id")
//    private SpecComponentType specComponentType;
//
//    @ManyToOne(fetch = FetchType.LAZY) // Lazy fetch SubCategoryType
//    @JoinColumn(name = "id")
//    private SubCategoryType subCategoryType;
//
//    public SpecificationEntry() {
//    }
//
//    public SpecificationEntry(SpecComponentType specComponentType, SubCategoryType subCategoryType) {
//        this.specComponentType = specComponentType;
//        this.subCategoryType = subCategoryType;
//    }
//
//    @Override
//    public String toString() {
//        return "SpecComponentType: " + (specComponentType != null ? specComponentType.getTypeName() : null) +
//                ", SubCategoryType: " + (subCategoryType != null ? subCategoryType.getTypeName() : null);
//    }
//}

@Setter
@Getter
public class SpecificationEntry {
    private Long key;
    private Long value;

    public SpecificationEntry() {
    }

    public SpecificationEntry(Long key, Long value) {
        this.key = key;
        this.value = value;
    }

    @Override
    public String toString() {
        return key + ":" + value;
    }
}

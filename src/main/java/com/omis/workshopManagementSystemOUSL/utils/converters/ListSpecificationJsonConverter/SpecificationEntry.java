package com.omis.workshopManagementSystemOUSL.utils.converters.ListSpecificationJsonConverter;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class SpecificationEntry {
    private int key;
    private int value;

    public SpecificationEntry() {
    }

    public SpecificationEntry(int key, int value) {
        this.key = key;
        this.value = value;
    }

    @Override
    public String toString() {
        return key + ":" + value;
    }
}

package com.omis.workshopManagementSystemOUSL.utils.converters.ListSpecificationJsonConverter;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

import java.util.ArrayList;
import java.util.List;

@Converter
public class ListSpecificationJsonConverter implements AttributeConverter<List<SpecificationEntry>, String> {
    private final ObjectMapper objectMapper;

    // Constructor to initialize the ObjectMapper
    public ListSpecificationJsonConverter() {
        objectMapper = new ObjectMapper();
        // Ensure null values are included during serialization
        objectMapper.setSerializationInclusion(JsonInclude.Include.ALWAYS);
    }

    @Override
    public String convertToDatabaseColumn(List<SpecificationEntry> attribute) {
        if (attribute == null || attribute.isEmpty()) {
            return "[]"; // Return an empty JSON array if the list is null or empty
        }
        try {
            // Convert the list to a JSON string
            return objectMapper.writeValueAsString(attribute);
        } catch (Exception e) {
            throw new RuntimeException("Failed to serialize attribute to JSON: " + attribute, e);
        }
    }

    @Override
    public List<SpecificationEntry> convertToEntityAttribute(String dbData) {
        if (dbData == null || dbData.isEmpty() || dbData.equals("[]")) {
            return new ArrayList<>(); // Return an empty list if the input is null, empty, or an empty JSON array
        }
        try {
            // Convert the JSON string back to a list of SpecificationEntry objects
            return objectMapper.readValue(dbData, new TypeReference<List<SpecificationEntry>>() {});
        } catch (Exception e) {
            throw new RuntimeException("Failed to parse JSON to attribute: " + dbData, e);
        }
    }
}

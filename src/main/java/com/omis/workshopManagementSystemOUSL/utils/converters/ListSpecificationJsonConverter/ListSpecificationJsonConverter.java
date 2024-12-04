package com.omis.workshopManagementSystemOUSL.utils.converters.ListSpecificationJsonConverter;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

import java.util.ArrayList;
import java.util.List;

@Converter
public class ListSpecificationJsonConverter implements AttributeConverter<List<SpecificationEntry>, String> {
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public String convertToDatabaseColumn(List<SpecificationEntry> attribute) {
        if (attribute == null || attribute.isEmpty()) {
            return "[]"; // Return empty JSON array if attribute is null or empty
        }
        try {
            // Use ObjectMapper to convert list to JSON string
            return objectMapper.writeValueAsString(attribute);
        } catch (Exception e) {
            throw new RuntimeException("Failed to serialize attribute to JSON", e);
        }
    }


    @Override
    public List<SpecificationEntry> convertToEntityAttribute(String dbData) {
        if (dbData == null || dbData.isEmpty() || dbData.equals("[]")) {
            return new ArrayList<>();
        }
        try {
            return objectMapper.readValue(dbData, new TypeReference<List<SpecificationEntry>>() {});
        } catch (Exception e) {
            throw new RuntimeException("Failed to parse JSON: " + dbData, e);
        }
    }

}

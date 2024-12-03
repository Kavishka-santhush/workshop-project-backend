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
            return "[]";
        }
        // Convert List<SpecificationEntry> to custom JSON string format
        List<String> formattedEntries = new ArrayList<>();
        for (SpecificationEntry entry : attribute) {
            formattedEntries.add(entry.toString());
        }
        return "[" + String.join(", ", formattedEntries) + "]";
    }

    @Override
    public List<SpecificationEntry> convertToEntityAttribute(String dbData) {
        if (dbData == null || dbData.isEmpty() || dbData.equals("[]")) {
            return new ArrayList<>();
        }

        try {
            // Try to parse as structured JSON (e.g., [{"key":1,"value":1}, ...])
            if (dbData.startsWith("[{")) {
                return objectMapper.readValue(dbData, new TypeReference<List<SpecificationEntry>>() {});
            }

            // Handle custom format [1:1, 2:1]
            dbData = dbData.replace("[", "").replace("]", ""); // Remove brackets
            String[] pairs = dbData.split(",\\s*");
            List<SpecificationEntry> result = new ArrayList<>();
            for (String pair : pairs) {
                String[] keyValue = pair.split(":");
                int key = Integer.parseInt(keyValue[0]);
                int value = Integer.parseInt(keyValue[1]);
                result.add(new SpecificationEntry(key, value));
            }
            return result;
        } catch (Exception e) {
            throw new RuntimeException("Failed to parse JSON: " + dbData, e);
        }
    }
}

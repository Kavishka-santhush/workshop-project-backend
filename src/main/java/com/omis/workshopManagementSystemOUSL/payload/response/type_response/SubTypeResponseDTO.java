package com.omis.workshopManagementSystemOUSL.payload.response.type_response;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.List;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class SubTypeResponseDTO extends TypeResponseDTO{
    @JsonProperty("namingLogic")
    private List<Integer> namingLogic;

    public SubTypeResponseDTO(Long id, String typeName, List<Integer> namingLogic) {
        super(id, typeName);
        this.namingLogic = namingLogic;
    }
}

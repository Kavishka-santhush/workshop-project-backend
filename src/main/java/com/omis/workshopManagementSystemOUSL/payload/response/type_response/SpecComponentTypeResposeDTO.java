package com.omis.workshopManagementSystemOUSL.payload.response.type_response;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.List;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class SpecComponentTypeResposeDTO extends TypeResponseDTO{
    
    private String namingPostfix;

    public SpecComponentTypeResposeDTO(Long id, String typeName, String namingPostfix) {
        super(id, typeName);
        this.namingPostfix = namingPostfix;
    }
}

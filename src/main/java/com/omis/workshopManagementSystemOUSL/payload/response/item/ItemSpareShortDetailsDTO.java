package com.omis.workshopManagementSystemOUSL.payload.response.item;


import lombok.*;

@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class ItemSpareShortDetailsDTO {
    private Long id;
    private String itemSerialNumber;
    private String itemName;
}

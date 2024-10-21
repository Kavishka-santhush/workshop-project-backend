package com.omis.workshopManagementSystemOUSL.payload.response.supplier_response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SupplierResponseDTO {
    private Long id;
    private String supplierName;
    private String supplierAddress;
    private String contactNumber;
    private String emailAddress;
}
package com.omis.workshopManagementSystemOUSL.payload.request.supplier_request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SupplierRequestDTO {
    private String supplierName;
    private String supplierAddress;
    private String contactNumber;
    private String emailAddress;
}

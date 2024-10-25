package com.omis.workshopManagementSystemOUSL.service.type;

import com.omis.workshopManagementSystemOUSL.models.type.InvoiceType;
import com.omis.workshopManagementSystemOUSL.payload.response.type_response.TypeResponseDTO;

public interface InvoiceTypeService extends TypeService<InvoiceType> {
    TypeResponseDTO setCategory(String categoryName);
}

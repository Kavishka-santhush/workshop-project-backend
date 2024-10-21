package com.omis.workshopManagementSystemOUSL.service.category;

import com.omis.workshopManagementSystemOUSL.models.category.InvoiceType;
import com.omis.workshopManagementSystemOUSL.payload.response.category_response.CategoryResponseDTO;

public interface InvoiceTypeService extends CategoryService<InvoiceType>{
    CategoryResponseDTO setCategory(String categoryName);
}

package com.omis.workshopManagementSystemOUSL.service.category.imple;

import com.omis.workshopManagementSystemOUSL.payload.response.category_response.CategoryResponseDTO;
import com.omis.workshopManagementSystemOUSL.service.category.RoleTypeService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoleTypeServiceImple implements RoleTypeService {

    @Override
    public List<CategoryResponseDTO> getAllCategories() {
        return List.of();
    }

    @Override
    public CategoryResponseDTO editCategory(Long id, String newCategoryName) {
        return null;
    }

    @Override
    public CategoryResponseDTO deleteCategory(Long itemId) {
        return null;
    }
}

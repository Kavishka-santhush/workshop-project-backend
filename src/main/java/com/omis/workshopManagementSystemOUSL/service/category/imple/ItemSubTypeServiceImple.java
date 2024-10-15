package com.omis.workshopManagementSystemOUSL.service.category.imple;

import com.omis.workshopManagementSystemOUSL.models.category.ItemSubType;
import com.omis.workshopManagementSystemOUSL.models.category.ItemType;
import com.omis.workshopManagementSystemOUSL.payload.request.category_request.ItemSubTypeRequestDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.category_response.CategoryResponseDTO;
import com.omis.workshopManagementSystemOUSL.repository.ItemSubTypeRepository;
import com.omis.workshopManagementSystemOUSL.repository.ItemTypeRepository;
import com.omis.workshopManagementSystemOUSL.service.category.ItemSubTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ItemSubTypeServiceImple implements ItemSubTypeService {

    @Autowired
    private ItemSubTypeRepository itemSubTypeRepository;

    @Autowired
    private ItemTypeRepository itemTypeRepository;

    @Override
    // Method to get subtypes by itemTypeId
    public List<CategoryResponseDTO> getItemSubTypes (ItemSubTypeRequestDTO requestDTO) {
        // Fetch the itemType by its ID
        ItemType itemType = itemTypeRepository.findById(requestDTO.getItemTypeId())
                .orElseThrow(() -> new RuntimeException("ItemType not found"));

        // Find all ItemSubTypes related to this itemType
        List<ItemSubType> itemSubTypes = itemSubTypeRepository.findByItemType(itemType);

        // Convert the list of ItemSubType to ItemSubTypeResponseDTO
        return itemSubTypes.stream()
                .map(subType -> new CategoryResponseDTO(subType.getId(), subType.getCategoryName()))
                .collect(Collectors.toList());
    }

    @Override
    public List<CategoryResponseDTO> getAllCategories() {
        return List.of();
    }
}

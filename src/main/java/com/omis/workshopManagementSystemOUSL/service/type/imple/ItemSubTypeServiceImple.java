package com.omis.workshopManagementSystemOUSL.service.type.imple;

import com.omis.workshopManagementSystemOUSL.models.type.ItemSubType;
import com.omis.workshopManagementSystemOUSL.models.type.ItemType;
import com.omis.workshopManagementSystemOUSL.payload.response.type_response.SubTypeResponseDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.type_response.TypeResponseDTO;
import com.omis.workshopManagementSystemOUSL.repository.type.ItemSubTypeRepository;
import com.omis.workshopManagementSystemOUSL.repository.type.ItemTypeRepository;
import com.omis.workshopManagementSystemOUSL.service.type.ItemSubTypeService;
import com.omis.workshopManagementSystemOUSL.service.type.ItemTypeService;
import com.omis.workshopManagementSystemOUSL.utils.exeption_handler.exceptions.ResourceNotFoundException;
import jakarta.transaction.Transactional;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class ItemSubTypeServiceImple implements ItemSubTypeService {

    @Autowired
    ItemTypeService itemTypeService;
    @Autowired
    private ItemSubTypeRepository itemSubTypeRepository;

    @Autowired
    private ItemTypeRepository itemTypeRepository;

    @Override
    public List<SubTypeResponseDTO> getItemSubTypes(Long id) {
        // Fetch the itemType by its ID
        ItemType itemType = itemTypeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Subtype not found"));

        // Find all ItemSubTypes related to this itemType where isDeleted is false
        List<ItemSubType> itemSubTypes = itemSubTypeRepository.findByItemTypeAndIsDeletedFalse(itemType);

        // Convert the list of ItemSubType to TypeResponseDTO
        List<SubTypeResponseDTO> subTypeResponseDTOS = itemSubTypes.stream()
                .map(subType -> {return new SubTypeResponseDTO(subType.getId(), subType.getTypeName(), subType.getNamingLogic());})
                .collect(Collectors.toList());
        subTypeResponseDTOS.sort(Comparator.comparing(SubTypeResponseDTO::getId));
        return subTypeResponseDTOS;
    }

    @Override
    public List<SubTypeResponseDTO> getAllSubTypes() {
        // Find all ItemSubTypes related to this itemType where isDeleted is false
        List<ItemSubType> itemSubTypes = itemSubTypeRepository.findAllByIsDeletedFalse();
        // Convert the list of ItemSubType to TypeResponseDTO
        List<SubTypeResponseDTO> subTypeResponseDTOS = itemSubTypes.stream()
                .map(subType -> {return new SubTypeResponseDTO(subType.getId(), subType.getTypeName(), subType.getNamingLogic());})
                .collect(Collectors.toList());
        subTypeResponseDTOS.sort(Comparator.comparing(SubTypeResponseDTO::getId));
        return subTypeResponseDTOS;
    }

    @Override
    public List<TypeResponseDTO> getAllCategories() {
        return new ArrayList<>();
    }


    @Override
    public TypeResponseDTO editCategory(Long id, String newCategoryName) {
        // Convert categoryName to lowercase for case-insensitive comparison
        String normalizedNewCategoryName = newCategoryName.toLowerCase();
        // Check if a type with the same name already exists
        itemSubTypeRepository.findByTypeNameIgnoreCase(normalizedNewCategoryName)
                .ifPresent(existingCategory -> {
                    throw new IllegalArgumentException("Subtype already exists with name: " + normalizedNewCategoryName);
                });
        // Find the existing type by its id
        ItemSubType itemSubType = itemSubTypeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Subtype not found"));
        // Update the categoryName
        itemSubType.setTypeName(newCategoryName);
        // Save the updated itemType back to the repository
        ItemSubType updatedItemType = itemSubTypeRepository.save(itemSubType);
        // Return the updated response DTO
        return new TypeResponseDTO(updatedItemType.getId(), updatedItemType.getTypeName());
    }

    @Override
    public TypeResponseDTO deleteCategory(Long itemId) {
        // Find the type by ID, throw exception if not found
        ItemSubType itemSubType = itemSubTypeRepository.findById(itemId)
                .orElseThrow(() -> new ResourceNotFoundException("Subtype not found"));
        // Delete the type type from the repository
        itemSubType.setIsDeleted(true);
        // Save the updated itemType back to the repository
        ItemSubType updatedItemType = itemSubTypeRepository.save(itemSubType);
        // Return the response DTO containing details of the deleted type
        return new TypeResponseDTO(updatedItemType.getId(), updatedItemType.getTypeName());
    }

    @Override
    public TypeResponseDTO setCategory(Long itemTypeId, String categoryName) {
        // Convert categoryName to lowercase for case-insensitive comparison
        String normalizedCategoryName = categoryName.toLowerCase();

        // Check if a type with the same name already exists
        itemSubTypeRepository.findByTypeNameIgnoreCase(normalizedCategoryName)
                .ifPresent(existingCategory -> {
                    throw new IllegalArgumentException("Subtype already exists with name: " + normalizedCategoryName);
                });

        // Create a new ItemSubType object
        ItemSubType itemSubType = new ItemSubType();
        itemSubType.setItemType(itemTypeService.getCategory(itemTypeId));
        itemSubType.setTypeName(categoryName);  // Save the original case

        // Save the new type to the repository
        ItemSubType savedCategory = itemSubTypeRepository.save(itemSubType);

        // Return the response DTO
        return new TypeResponseDTO(savedCategory.getId(), savedCategory.getTypeName());
    }

    @Override
    public TypeResponseDTO setItemSubTypeSpecification(Long item_sub_type_id, List<Integer> component_list_naming_order, List<Integer> component_list_order) {
        // Find entity or throw exception
        ItemSubType itemSubType = itemSubTypeRepository.findById(item_sub_type_id).orElseThrow(() -> new EntityNotFoundException("ItemSubType with ID " + item_sub_type_id + " not found."));

        itemSubType.setNamingLogic(component_list_naming_order);

        itemSubType.setSpecComponentOrder(component_list_order);

        // Save changes to database
        itemSubTypeRepository.save(itemSubType);

        // Return updated entity details
        return new TypeResponseDTO(itemSubType.getId(), itemSubType.getTypeName());
    }


    public ItemSubType getItemSubTypeById(Long item_sub_type_id) {
        ItemSubType itemSubType = itemSubTypeRepository.findById(item_sub_type_id).orElseThrow(() -> new EntityNotFoundException("ItemSubType with ID " + item_sub_type_id + " not found."));
        return  itemSubType;
    }

    public ItemSubType getTypeSubTypeByTypeName(String typeName) {

        return itemSubTypeRepository.findByTypeNameIgnoreCase(typeName)
                .orElseThrow(() -> new ResourceNotFoundException("ItemSubType not found with name: " + typeName));
    }

}

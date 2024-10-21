package com.omis.workshopManagementSystemOUSL.utils.data_loader;

import com.omis.workshopManagementSystemOUSL.models.category.ItemSubType;
import com.omis.workshopManagementSystemOUSL.models.category.ItemType;
import com.omis.workshopManagementSystemOUSL.repository.category.ItemSubTypeRepository;
import com.omis.workshopManagementSystemOUSL.repository.category.ItemTypeRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;

@Component
public class CategoryDataLoader implements CommandLineRunner {

    private final ItemSubTypeRepository itemSubTypeRepository;
    private final ItemTypeRepository itemTypeRepository;

    public CategoryDataLoader(ItemSubTypeRepository itemSubTypeRepository, ItemTypeRepository itemTypeRepository) {
        this.itemSubTypeRepository = itemSubTypeRepository;
        this.itemTypeRepository = itemTypeRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        // Define an array of item types
        String[] itemTypes = {"Inventory", "Non-Inventory"};
        // Define an array of item subtypes
        String[] itemSubTypes = {"RAM", "CPU", "GPU", "Motherboard"};

        // Call addData method to save item types
        addData(itemTypes, ItemType.class, itemTypeRepository);
        // Call addData method to save item subtypes
        addData(itemSubTypes, ItemSubType.class, itemSubTypeRepository);
    }

    private <T> void addData(String[] data, Class<T> clazz, JpaRepository<T, Long> repository) {
        for (String name : data) {
            try {
                // Create an instance of the specified class
                T instance = clazz.getDeclaredConstructor().newInstance();

                // Use reflection to set the category name based on the class type
                if (instance instanceof ItemSubType) {
                    ((ItemSubType) instance).setCategoryName(name);
                } else if (instance instanceof ItemType) {
                    ((ItemType) instance).setCategoryName(name);
                }

                // Save to the repository
                repository.save(instance);
            } catch (Exception e) {
                e.printStackTrace(); // Handle exceptions as needed
            }
        }
    }
}

//package com.omis.workshopManagementSystemOUSL.utils.data_loader;
//
//import com.omis.workshopManagementSystemOUSL.models.type.*;
//import com.omis.workshopManagementSystemOUSL.repository.type.*;
//import org.springframework.boot.CommandLineRunner;
//import org.springframework.stereotype.Component;
//
//import java.util.*;
//
//@Component
//public class CategoryDataLoader implements CommandLineRunner {
//
//    private final ItemSubTypeRepository itemSubTypeRepository;
//    private final ItemTypeRepository itemTypeRepository;
//    private final InvoiceTypeRepository invoiceTypeRepository;
//    private final RoleTypeRepository roleTypeRepository;
//    private final SpecComponentTypeRepository specComponentTypeRepository;
//
//    public CategoryDataLoader(
//            ItemSubTypeRepository itemSubTypeRepository,
//            ItemTypeRepository itemTypeRepository,
//            InvoiceTypeRepository invoiceTypeRepository,
//            RoleTypeRepository roleTypeRepository,
//            SpecComponentTypeRepository specComponentTypeRepository) {
//        this.itemSubTypeRepository = itemSubTypeRepository;
//        this.itemTypeRepository = itemTypeRepository;
//        this.invoiceTypeRepository = invoiceTypeRepository;
//        this.roleTypeRepository = roleTypeRepository;
//        this.specComponentTypeRepository = specComponentTypeRepository;
//    }
//
//    @Override
//    public void run(String... args) throws Exception {
//        // Define an array of type types
//        String[] itemTypes = {"Electronic", "Computer"};
//
//        // Define the type subtypes associated with each type type
//        Map<String, List<ItemSubType>> subTypeMap = new HashMap<>();
//
//        // Type sub types dataset for Computer
//        List<ItemSubType> computerSubTypes = new ArrayList<>();
//        computerSubTypes.add(createSubType("Computer"));
//        computerSubTypes.add(createSubType("Laptop"));
//        computerSubTypes.add(createSubType("RAM"));
//        computerSubTypes.add(createSubType("Monitor"));
//        computerSubTypes.add(createSubType("Keyboard"));
//        computerSubTypes.add(createSubType("Mouse"));
//        computerSubTypes.add(createSubType("Motherboard"));
//        computerSubTypes.add(createSubType("Graphics Card"));
//        computerSubTypes.add(createSubType("Power Supply"));
//        computerSubTypes.add(createSubType("SSD"));
//        computerSubTypes.add(createSubType("HDD"));
//        computerSubTypes.add(createSubType("Cooling Fan"));
//        computerSubTypes.add(createSubType("Optical Drive"));
//        computerSubTypes.add(createSubType("CPU"));
//        computerSubTypes.add(createSubType("Network Card"));
//
//        // Type sub types dataset for Electronic
//        List<ItemSubType> electronicSubTypes = new ArrayList<>();
//        electronicSubTypes.add(createSubType("Printer"));
//        electronicSubTypes.add(createSubType("Oscilloscope"));
//
//        // Add the subtypes to the map
//        subTypeMap.put("Computer", computerSubTypes);
//        subTypeMap.put("Electronic", electronicSubTypes);
//
//        // Save type types and their associated subtypes
//        for (String itemTypeName : itemTypes) {
//            ItemType itemType = new ItemType();
//            itemType.setTypeName(itemTypeName);
//
//            List<ItemSubType> subTypes = subTypeMap.get(itemTypeName);
//
//            // Set the itemType in each subType before saving
//            for (ItemSubType subType : subTypes) {
//                subType.setItemType(itemType);  // This sets the foreign key relation
//            }
//
//            itemType.setItemSubTypes(subTypes);
//            itemTypeRepository.save(itemType);
//        }
//
//        createInvoiceType();
//        createRoleType();
//        createSpecComponentType();
//
////        List<Long> specComponentTypeIds = List.of(1L, 2L, 3L);
////        associateSpecComponentTypesToSpecificSubTypeById(3L, specComponentTypeIds);
//    }
//
//    private ItemSubType createSubType(String name) {
//        ItemSubType subType = new ItemSubType();
//        subType.setTypeName(name);
//        return subType;
//    }
//
//    private void createInvoiceType() {
//        String[] invoiceTypes = {"Inventory", "Non-Inventory"};
//        for (int i = 0; i < invoiceTypes.length; i++) {
//            InvoiceType invoiceType = new InvoiceType();
//            invoiceType.setTypeName(invoiceTypes[i]);
//            invoiceTypeRepository.save(invoiceType);
//        }
//    }
//
//    private void createRoleType() {
//        String[] roleTypes = {"Technician", "Manager", "Staff", "Department Head"};
//        for (int i = 0; i < roleTypes.length; i++) {
//            RoleType roleType = new RoleType();
//            roleType.setTypeName(roleTypes[i]);
//            roleTypeRepository.save(roleType);
//        }
//    }
//
//    private void createSpecComponentType() {
//        String[] specComponentTypes = {
//                "Brand", "Model",
//                "CPU Gen", "CPU Type",
//                "HDD Storage", "SSD Storage", "SSD Type",
//                "RAM Type", "RAM Bus Speed", "RAM Size",
//                "GPU Memory Size",
//                "Operating System", "Screen Size", "Battery Capacity",
//                "Power Supply Wattage", "Motherboard Chipset", "Network Card Type", "USB Ports",
//                "Resolution", "Speed", "Color"
//        };
//
//        for (String typeName : specComponentTypes) {
//            SpecComponentType specComponentType = new SpecComponentType();
//            specComponentType.setTypeName(typeName);
//            specComponentTypeRepository.save(specComponentType);
//        }
//    }
//
//
////    private void associateSpecComponentTypesToSpecificSubTypeById(Long subTypeId, List<Long> specComponentTypeIds) {
////        // Fetch the specific ItemSubType by its ID
////        ItemSubType subType = itemSubTypeRepository.findById(subTypeId).orElse(null);
////
////        if (subType != null) {
////            // Initialize the collection if it's null (important for lazy loading)
////            if (subType.getSpecComponentTypes() == null) {
////                subType.setSpecComponentTypes(new HashSet<>());
////            }
////            // Fetch the SpecComponentType entities by their IDs
////            List<SpecComponentType> specComponentTypes = specComponentTypeRepository.findAllById(specComponentTypeIds);
////
////            // Associate the specific SpecComponentTypes with the specific ItemSubType
////            subType.getSpecComponentTypes().addAll(specComponentTypes);
////
////            // Save the updated subtype to persist the relationship
////            itemSubTypeRepository.save(subType);
////        } else {
////            System.out.println("ItemSubType with ID '" + subTypeId + "' not found.");
////        }
////    }
//
//
//}

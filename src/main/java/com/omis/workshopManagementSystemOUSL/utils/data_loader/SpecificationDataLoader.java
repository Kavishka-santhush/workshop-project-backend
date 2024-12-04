package com.omis.workshopManagementSystemOUSL.utils.data_loader;

import com.omis.workshopManagementSystemOUSL.models.specification.Specification;
import com.omis.workshopManagementSystemOUSL.models.supplier.Supplier;
import com.omis.workshopManagementSystemOUSL.models.type.ItemSubType;
import com.omis.workshopManagementSystemOUSL.repository.specification.SpecificationRepository;
import com.omis.workshopManagementSystemOUSL.repository.supplier.SupplierRepository;
import com.omis.workshopManagementSystemOUSL.repository.type.ItemSubTypeRepository;
import com.omis.workshopManagementSystemOUSL.service.supplier.imple.SupplierServiceImpl;
import com.omis.workshopManagementSystemOUSL.service.type.imple.ItemSubTypeServiceImple;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class SpecificationDataLoader implements CommandLineRunner {

    private final SpecificationRepository specificationRepository;
    private final ItemSubTypeServiceImple itemSubTypeServiceImple;


    @Autowired
    SupplierRepository supplierRepository;


    public SpecificationDataLoader(SpecificationRepository specificationRepository, ItemSubTypeServiceImple itemSubTypeServiceImple) {
        this.specificationRepository = specificationRepository;
        this.itemSubTypeServiceImple = itemSubTypeServiceImple;
    }

    @Override
    public void run(String... args) throws Exception {

        // Check if specifications already exist
        if (specificationRepository.count() == 0) {


            ItemSubType computer = itemSubTypeServiceImple.getTypeSubTypeByTypeName("Computer");
            ItemSubType laptop = itemSubTypeServiceImple.getTypeSubTypeByTypeName("Laptop");

            Long supplierID = Long.valueOf(1);

            Supplier supplier = new Supplier(supplierID, "ABC", "No 23 Nugegoda", "0771234567", "supplier@gmail.com");

            supplierRepository.save(supplier);

            // Create sample specifications using existing ItemSubType
            Specification spec1 = new Specification(null, "Dell XPS 15 9530 13th Gen Core i7-13700H 32GB RAM RTX 4070", "13th Gen Core i7-13700H 32GB RAM RTX 4070", true, laptop);
            Specification spec2 = new Specification(null, "MacBook Pro 16 (2023) Apple M2 Max 32GB RAM 38-core GPU", "Apple M2 Max 32GB RAM 38-core GPU", true, laptop);
            Specification spec3 = new Specification(null, "Acer Predator Helios 18 13th Gen Core i9-13900HX 32GB RAM RTX 4080", "13th Gen Core i9-13900HX 32GB RAM RTX 4080", true, laptop);
            Specification spec4 = new Specification(null, "ASUS ZenBook Pro 14 Duo OLED 13th Gen Core i7-13700H 16GB RAM RTX 3050", "13th Gen Core i7-13700H 16GB RAM RTX 3050", true, laptop);
            Specification spec5 = new Specification(null, "HP Omen 16 AMD Ryzen 9 7940HS 32GB RAM RTX 4070", "AMD Ryzen 9 7940HS 32GB RAM RTX 4070", true, laptop);
            Specification spec6 = new Specification(null, "Alienware Aurora R15 13th Gen Core i9-13900KF 32GB RAM RTX 4090", "13th Gen Core i9-13900KF 32GB RAM RTX 4090", true, computer);
            Specification spec7 = new Specification(null, "Corsair Vengeance i7400 13th Gen Core i7-13700K 32GB RAM RTX 4070 Ti", "13th Gen Core i7-13700K 32GB RAM RTX 4070 Ti", true, computer);
            Specification spec8 = new Specification(null, "HP Envy Desktop TE01 Core i7-12700 16GB RAM RTX 3060", "Core i7-12700 16GB RAM RTX 3060", true, computer);
            Specification spec9 = new Specification(null, "MSI Aegis RS 13th Gen Core i9-13900K 32GB RAM RTX 4080", "13th Gen Core i9-13900K 32GB RAM RTX 4080", true, computer);
            Specification spec10 = new Specification(null, "Lenovo Legion Tower 7i 13th Gen Core i9-13900KF 32GB RAM RTX 4090", "13th Gen Core i9-13900KF 32GB RAM RTX 4090", true, computer);


            // Save specifications
            specificationRepository.save(spec1);
            specificationRepository.save(spec2);
            specificationRepository.save(spec3);
            specificationRepository.save(spec4);
            specificationRepository.save(spec5);
            specificationRepository.save(spec6);
            specificationRepository.save(spec7);
            specificationRepository.save(spec8);
            specificationRepository.save(spec9);
            specificationRepository.save(spec10);

        }
    }
}

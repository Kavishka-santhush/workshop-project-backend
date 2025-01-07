package com.omis.workshopManagementSystemOUSL.service.job.impl;

import com.omis.workshopManagementSystemOUSL.models.item.Item;
import com.omis.workshopManagementSystemOUSL.models.job.JobSparePart;
import com.omis.workshopManagementSystemOUSL.payload.response.item_creation_response.ItemResponseDTO;
import com.omis.workshopManagementSystemOUSL.repository.item.ItemRepository;
import com.omis.workshopManagementSystemOUSL.repository.job.JobSparePartsRepository;
import com.omis.workshopManagementSystemOUSL.service.job.JobSparePartsService;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class JobSparePartsServicImple implements JobSparePartsService {

    @Autowired
    ModelMapper modelMapper;

    @Autowired
    JobSparePartsRepository jobSparePartsRepository;
    @Autowired
    private ItemRepository itemRepository;

    @Override
    public List<JobSparePart> addSpareParts(List<JobSparePart> jobSparePart) {


        //update the item status to false
        // true: item is working
        // false : item is not working

        for (JobSparePart jsp : jobSparePart) {
            Item item = itemRepository.findById(jsp.getItemId()).orElseThrow(()
                    -> new RuntimeException("Item not found.!"));
            item.setStatus(false);
            //save to db
            itemRepository.save(item);
        }


        return jobSparePartsRepository.saveAll(jobSparePart);
    }

    @Override
    public List<JobSparePart> getAllSparePartsByJobId(Long jobId) {
        return jobSparePartsRepository.findAllById(Collections.singleton(jobId));
    }

    @Transactional
    @Override
    public String deleteSparePartsByJobId(Long id) {


        if (jobSparePartsRepository.existsById(id)) {

            //get the sparePartsList of the job

            List<JobSparePart> jobSpareParts = jobSparePartsRepository.findAllById(Collections.singleton(id));

            for (JobSparePart jsp : jobSpareParts) {
                Item item = itemRepository.findById(jsp.getItemId()).orElseThrow(()
                        -> new RuntimeException("Item not found.!"));
                item.setStatus(true);
                //save to db
                itemRepository.save(item);
            }




            jobSparePartsRepository.deleteById(id);
            return "success";
        }

        return "not found";
    }

    @Override
    public List<ItemResponseDTO> searchNonInventoryItemBySerialNo(String serialNo) {
        return jobSparePartsRepository.SearchNonInventoryItemBySerialNo(serialNo).stream()
                .map(item -> modelMapper.map(item, ItemResponseDTO.class))
                .collect(Collectors.toList());
    }
}



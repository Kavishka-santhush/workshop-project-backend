package com.omis.workshopManagementSystemOUSL.mapper;

import com.omis.workshopManagementSystemOUSL.models.item.Item;
import com.omis.workshopManagementSystemOUSL.models.job.Job;
import com.omis.workshopManagementSystemOUSL.models.user.User;
import com.omis.workshopManagementSystemOUSL.payload.request.job_creation_request.JobCreationDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.job_responce.JobResponseDTO;
import com.omis.workshopManagementSystemOUSL.repository.item.ItemRepository;
import com.omis.workshopManagementSystemOUSL.repository.user.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class JobMapper {


    @Autowired
    ItemRepository itemRepository;

    @Autowired
    UserRepository userRepository;

    public Job toJob(JobCreationDTO dto) {
        var job = new Job();
        job.setFaultDescription(dto.getFaultDescription());

        // Fetch the user from the db
        User user = userRepository.findById(dto.getCreatedPersonId())
                .orElseThrow(() -> new RuntimeException("User not found!"));
        job.setCreatedPerson(user);


        // Fetch the item from the db
        Item item = itemRepository.findBySerialNo(dto.getItemSerialNo())
                .orElseThrow(() -> new RuntimeException("Item not found.!"));
        job.setItem(item);

        //Fetch the created Person
        User itemOwner = userRepository.findById(dto.getItemOwnerId())
                .orElseThrow(() -> new RuntimeException("Item owner not found!"));
        job.setItemOwner(itemOwner);


        return job;
    }

    public JobResponseDTO toJobResponseDTO(Job job) {
        var jobResponseDTO = new JobResponseDTO();

        jobResponseDTO.setJobId(job.getJobId());
        jobResponseDTO.setJobNo(job.getJobNo());
        jobResponseDTO.setFaultDescription(job.getFaultDescription());
        jobResponseDTO.setJobCreatedPersonId(job.getCreatedPerson().getUserId());
        jobResponseDTO.setJobCreatedPersonName(job.getCreatedPerson().getFullName());
        jobResponseDTO.setItemName(job.getItem().getItemName());
        jobResponseDTO.setItemSerialNo(job.getItem().getSerialNo());

        return jobResponseDTO;
    }
}

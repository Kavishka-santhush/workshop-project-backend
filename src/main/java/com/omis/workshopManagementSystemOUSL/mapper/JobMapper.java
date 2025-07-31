package com.omis.workshopManagementSystemOUSL.mapper;

import com.omis.workshopManagementSystemOUSL.models.item.Item;
import com.omis.workshopManagementSystemOUSL.models.job.Job;
import com.omis.workshopManagementSystemOUSL.models.job.JobStatus;
import com.omis.workshopManagementSystemOUSL.models.status.EStatus;
import com.omis.workshopManagementSystemOUSL.models.user.User;
import com.omis.workshopManagementSystemOUSL.payload.request.job_creation_request.JobCreationDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.job_responce.FullJobDetailsDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.job_responce.JobResponseDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.job_responce.JobResponseShortDTO;
import com.omis.workshopManagementSystemOUSL.repository.item.ItemRepository;
import com.omis.workshopManagementSystemOUSL.repository.job.JobStatusRepository;
import com.omis.workshopManagementSystemOUSL.repository.condemnation.CondemnationRequestRepository;
import com.omis.workshopManagementSystemOUSL.repository.status.StatusRepo;
import com.omis.workshopManagementSystemOUSL.repository.user.UserRepository;
import com.omis.workshopManagementSystemOUSL.security.services.UserDetailsImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.format.DateTimeFormatter;

@Service
public class JobMapper {


    @Autowired
    ItemRepository itemRepository;

    @Autowired
    UserRepository userRepository;
    @Autowired
    private JobStatusRepository jobStatusRepository;
    @Autowired
    private StatusRepo statusRepo;
    @Autowired
    private CondemnationRequestRepository condemnationRequestRepository;

    public Job toJob(JobCreationDTO dto) {
        var job = new Job();
        job.setFaultDescription(dto.getFaultDescription());

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();

        System.out.println(userDetails.getId());
        System.out.println(userDetails.getEmail());


        // Fetch the user from the db
        User user = userRepository.findById(userDetails.getId())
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

        //set current StatusService of the job
        //for newly created job : current StatusService is Pending
        job.setCurrentStatus(statusRepo.findStatusByStatus(EStatus.pending));

        //add other accessories
        job.setAccessories(dto.getOtherAccessories());

        return job;
    }

    public JobResponseDTO toJobResponseDTO(Job job) {
        var jobResponseDTO = new JobResponseDTO();

        jobResponseDTO.setJobId(job.getJobId());
        jobResponseDTO.setJobNo(job.getJobNo());
        jobResponseDTO.setFaultDescription(job.getFaultDescription());
        jobResponseDTO.setJobCreatedPersonId(job.getCreatedPerson().getUserId());
        jobResponseDTO.setJobCreatedPersonName(job.getCreatedPerson().getFullName());
        jobResponseDTO.setItemName(job.getItem().getSpecification().getItemName());
        jobResponseDTO.setItemSerialNo(job.getItem().getSerialNo());

        return jobResponseDTO;
    }

    public JobResponseShortDTO jobResponseShortDTO(Job job) {
        var dto = new JobResponseShortDTO();

        dto.setJobId(job.getJobId());
        dto.setJobNo(job.getJobNo());

        //retrieve and set latest StatusService of the job

        dto.setStatus(job.getCurrentStatus().getStatus().toString());

        if (job.getItem() != null) {
            dto.setItemSerialNo(job.getItem().getSerialNo() != null ? job.getItem().getSerialNo() : "--");
            dto.setItemName(job.getItem().getSpecification().getItemName() != null ? job.getItem().getSpecification().getItemName() : "--");
        } else {
            dto.setItemSerialNo("--");
            dto.setItemName("--");
        }

        //set technician informations
        if (job.getTechnician() != null) {
            dto.setTechnicianUserName(job.getTechnician().getUserName());
            dto.setTechnicianId(job.getTechnician().getUserId());
        } else {
            dto.setTechnicianUserName("--");
        }

        //set the item type
        dto.setItemType((job.getItem().getInvoiceItem().getSpecification().getItemSubType().getTypeName()));
        // indicate condemnation requests
        dto.setHasCondemnRequest(!condemnationRequestRepository.findByJobJobId(job.getJobId()).isEmpty());


// Define the date format you want to use for LocalDateTime
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("MMM dd, hh:mm a");

        // Format the createdDate if it's not null
        if (job.getCreatedDate() != null) {
            dto.setCreatedDate(job.getCreatedDate().format(dateTimeFormatter));
        } else {
            dto.setCreatedDate("--");
        }

        // Format the dueDate if it's not null
        if (job.getJobDueDate() != null) {
            dto.setDueDate(job.getJobDueDate().format(dateTimeFormatter));
        } else {
            dto.setDueDate("--");
        }


        return dto;
    }

    public FullJobDetailsDTO toFullJobDetailsDTO(Job job) {

        FullJobDetailsDTO dto = new FullJobDetailsDTO();
        dto.setJobId(job.getJobId());
        dto.setJobNo(job.getJobNo());
        dto.setItemName(job.getItem().getInvoiceItem().getSpecification().getItemName());
        dto.setItemSerialNo(job.getItem().getSerialNo());
        if(job.getCreatedPerson()!=null){
            dto.setCreatedBy(job.getCreatedPerson().getFullName());
        }

        // Define the date format  want to use for LocalDateTime
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("MMM dd, hh:mm a");

        // Format the createdDate if it's not null
        if (job.getCreatedDate() != null) {
            dto.setCreatedDate(job.getCreatedDate().format(dateTimeFormatter));
        } else {
            dto.setCreatedDate("--");
        }

        // Format the dueDate if it's not null
        if (job.getJobDueDate() != null) {
            dto.setDueDate(job.getJobDueDate().format(dateTimeFormatter));
        } else {
            dto.setDueDate("--");
        }

        dto.setFault(job.getFaultDescription());

        dto.setCurrentStatus(job.getCurrentStatus().getStatus().toString());

        //Warranty Details

//        dto.setWarrantyStatus();
        dto.setSupplierName(job.getItem().getInvoiceItem().getInvoice().getSupplier().getSupplierName());
        dto.setSupplierAddress(job.getItem().getInvoiceItem().getInvoice().getSupplier().getSupplierAddress());
        dto.setSupplierPhone(job.getItem().getInvoiceItem().getInvoice().getSupplier().getContactNumber());
        dto.setSupplierEmail(job.getItem().getInvoiceItem().getInvoice().getSupplier().getEmailAddress());


        return dto;

    }


}

package com.omis.workshopManagementSystemOUSL.service.Status.imple;

import com.omis.workshopManagementSystemOUSL.models.job.Job;
import com.omis.workshopManagementSystemOUSL.models.status.EStatus;
import com.omis.workshopManagementSystemOUSL.models.status.Status;
import com.omis.workshopManagementSystemOUSL.payload.response.job_responce.AcknowledgementDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.user_responce.userDetailsShortDTO;
import com.omis.workshopManagementSystemOUSL.repository.job.JobRepository;
import com.omis.workshopManagementSystemOUSL.repository.status.StatusRepo;
import com.omis.workshopManagementSystemOUSL.repository.user.UserRepository;
import com.omis.workshopManagementSystemOUSL.security.services.UserDetailsImpl;
import com.omis.workshopManagementSystemOUSL.service.Status.StatusService;
import com.omis.workshopManagementSystemOUSL.service.job.JobService;
import com.omis.workshopManagementSystemOUSL.service.user.UserService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;


@Service
@Transactional
public class StatusServiceImple implements StatusService {

    @Autowired
    UserService userService;
    @Autowired
    private StatusRepo statusRepo;
    @Autowired
    private JobRepository jobRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private JobService jobService;


    // retrieve status according to user role:
    @Override
    public List<Status> getStatusAccordingToRole() {

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();

        // Get the logged-in user's role
        String role = userService.getUserRole();

        List<Status> status = new ArrayList<>();

        // Retrieve status according to user role
        if ("ROLE_MANAGER".equals(role)) {
            // Managers can see all statuses
            status = statusRepo.findAll();
        } else if ("ROLE_TECHNICIAN".equals(role)) {
            // Technicians see only specific statuses
            status = statusRepo.findAllByStatusIn(List.of(EStatus.to_do, EStatus.working, EStatus.done, EStatus.waiting));
        } else if ("ROLE_HEAD_STAFF".equals(role)) {
            // Head staff can see pending and approved statuses
            status = statusRepo.findAllByStatusIn(List.of(EStatus.pending, EStatus.approved));
        } else if ("ROLE_NORMAL_STAFF".equals(role)) {
            // Normal staff can see only pending statuses
            status = statusRepo.findAllByStatusIn(List.of(EStatus.pending));
        }

        System.out.println(role);

        return status;
    }


    public AcknowledgementDTO getAcknowledgementDetails(Long jobRefNo) {

        Job job = jobRepository.findById(jobRefNo)
                .orElseThrow(() -> new RuntimeException("Job not found with reference number: " + jobRefNo));

        AcknowledgementDTO acknowledgement = new AcknowledgementDTO();

        acknowledgement.setJobId(job.getJobId());
        acknowledgement.setItemType(job.getItem().getInvoiceItem().getSpecification().getItemSubType().getTypeName());
        acknowledgement.setItemSerialNumber(job.getItem().getSerialNo());
        acknowledgement.setOtherAccessory(job.getAccessories());
        acknowledgement.setFault(job.getFaultDescription());
        acknowledgement.setRemarks(job.getRemarks());
        acknowledgement.setJobNo(job.getJobNo());

        String currentStatus = String.valueOf(job.getCurrentStatus().getStatus());
        acknowledgement.setCurrentStatus(currentStatus);

        // Get contact person (item owner)
        userDetailsShortDTO contactPerson = new userDetailsShortDTO();
        contactPerson.setFullName(job.getItemOwner().getFullName());
        contactPerson.setDepartment(job.getItemOwner().getDepartment().getDepartmentName());
        contactPerson.setPhone(job.getItemOwner().getPhoneNo());
        acknowledgement.setContactPerson(contactPerson);

        // Get authorized person
        userDetailsShortDTO authorizedPerson = new userDetailsShortDTO();
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();
        authorizedPerson.setFullName(userDetails.getUsername());
        acknowledgement.setAuthorizedPerson(authorizedPerson);

        // Get current system date and time as String
        LocalDateTime now = LocalDateTime.now();  // Get current date and time
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");  // Define the format
        String formattedDate = now.format(formatter);  // Convert the date to string using the format

        acknowledgement.setDateOfReceived(formattedDate);  // Set the formatted date string

        return acknowledgement;
    }

    @Override
    public String cancelAcknowledgement(Long jobId) {

        try {
            // Fetch the relevant job object from the database
            Job job = jobRepository.findById(jobId)
                    .orElseThrow(() -> new RuntimeException("Job not found."));

            // Fetch the status object for approved
            Status status = statusRepo.findById(2)
                    .orElseThrow(() -> new RuntimeException("Status not found."));

            job.setCurrentStatus(status);

            // Save the updated job
            jobRepository.save(job);

            return "success";
        }catch (Exception e) {
            return "fail";
        }



    }


}

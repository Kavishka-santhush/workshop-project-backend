package com.omis.workshopManagementSystemOUSL.service.Status.imple;

import com.omis.workshopManagementSystemOUSL.models.status.EStatus;
import com.omis.workshopManagementSystemOUSL.models.status.Status;
import com.omis.workshopManagementSystemOUSL.repository.status.StatusRepo;
import com.omis.workshopManagementSystemOUSL.repository.user.UserRepository;
import com.omis.workshopManagementSystemOUSL.security.services.UserDetailsImpl;
import com.omis.workshopManagementSystemOUSL.service.Status.StatusService;
import com.omis.workshopManagementSystemOUSL.service.user.Impl.UserServiceImpl;
import com.omis.workshopManagementSystemOUSL.service.user.UserService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;


@Service
@Transactional
public class StatusServiceImple implements StatusService {

    @Autowired
    UserService userService;
    @Autowired
    private StatusRepo statusRepo;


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

}

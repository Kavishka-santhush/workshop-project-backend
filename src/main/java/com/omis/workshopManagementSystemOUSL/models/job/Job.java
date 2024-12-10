package com.omis.workshopManagementSystemOUSL.models.job;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.omis.workshopManagementSystemOUSL.models.item.Item;
import com.omis.workshopManagementSystemOUSL.models.user.User;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "jobs")
public class Job {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "job_id")
    private Long jobId;

    @Column(name = "job_no")
    private Long jobNo;

    @Column(name = "fault_description")
    private String faultDescription;

    @Column(name = "approved_date")
    private LocalDateTime approvedDate;

    @Column(name = "submitted_date")
    private LocalDateTime submittedDate;

    @Column(name = "created_date")
    private LocalDateTime createdDate;

    @Column(name = "job_due_date")
    private LocalDateTime JobDueDate;

    @ManyToOne
    @JoinColumn(name = "created_person_id")
    private User createdPerson;

    @ManyToOne
    @JoinColumn(name = "item_serial_no", referencedColumnName = "serial_no")
    private Item item;

    @ManyToOne
    @JoinColumn(name = "item_owner_id")
    private User itemOwner;

    @ManyToOne
    @JoinColumn(name = "technician_id")
    private User technician;

    @JsonManagedReference
    @OneToMany(mappedBy = "jobId", fetch = FetchType.LAZY)
    List<JobStatus> status = new ArrayList();

    @Column(name = "is_deleted")
    private String isDeleted;

    @Column(name = "extentsion_no")
    private String extensionNo;

    @Column(name = "current_status")
    private String currentStatus;

    @Column(name = "accessories")
    private String accessories;


    @PrePersist
    protected void onCreate() {
        this.createdDate = LocalDateTime.now();
    }


//    @OneToMany(fetch = FetchType.LAZY)
//    @JoinTable(
//            name = "item_spare_parts",
//            joinColumns = { @JoinColumn(name = "job_id") },
//            inverseJoinColumns = { @JoinColumn(name = "item_id") }
//    )
//    private List<Item> spareParts = new ArrayList<>();




}

package com.omis.workshopManagementSystemOUSL.models.job;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.omis.workshopManagementSystemOUSL.models.item.Item;
import com.omis.workshopManagementSystemOUSL.models.status.Status;
import com.omis.workshopManagementSystemOUSL.models.user.User;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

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
    private LocalDateTime jobDueDate;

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
    private List<JobStatus> status = new ArrayList<>();

    @ManyToMany
    @JsonManagedReference
    @JoinTable(
            name = "job_spare_parts", // Name of the join table
            joinColumns = @JoinColumn(name = "job_id"), // Foreign key in the join table for Job
            inverseJoinColumns = @JoinColumn(name = "item_id") // Foreign key in the join table for Item
    )
    private List<Item> spareParts = new ArrayList<>();

    @Column(name = "is_deleted")
    private boolean isDeleted = false;

    @Column(name = "extension_no")
    private String extensionNo;

    @ManyToOne
    @JoinColumn(name = "current_status")
    private Status currentStatus;

    @Column(name = "accessories")
    private String accessories;

    @Column(name = "remarks")
    private String remarks;

    public Job(Long jobId) {
    }

    //private LocalDateTime dueDate;

    @PrePersist
    protected void onCreate() {
        this.createdDate = LocalDateTime.now();
    }
}

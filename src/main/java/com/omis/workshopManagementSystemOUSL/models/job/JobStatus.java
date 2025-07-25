package com.omis.workshopManagementSystemOUSL.models.job;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.omis.workshopManagementSystemOUSL.models.user.User;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "job_status")
public class JobStatus {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "status_id")
    private Long statusId;

    @Column(name = "status")
    private String status;

    @Column(name = "created_date")
    private LocalDateTime date;

    @Column(name = "comment")
    private String comment;

    @Column
    private Long sparePartId;

    //person who changed the StatusService
    @ManyToOne
    @JoinColumn(name = "created_person_id",referencedColumnName = "user_id")
    private User createdPerson;

    //related job for the StatusService
    @ManyToOne
    @JoinColumn(name = "job_id",referencedColumnName = "job_id")
    @JsonBackReference
    private Job jobId;

    @PrePersist
    protected void onCreate() {
        this.date = LocalDateTime.now();
    }
}

package com.omis.workshopManagementSystemOUSL.models.condemnation;

import com.omis.workshopManagementSystemOUSL.models.job.Job;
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
@Table(name = "condemnation_request")
public class CondemnationRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "job_id", referencedColumnName = "job_id")
    private Job job;

    @ManyToOne
    @JoinColumn(name = "requested_by", referencedColumnName = "user_id")
    private User requestedBy;

    @Column(name = "message", columnDefinition = "TEXT")
    private String message;

    @Column(name = "requested_on")
    private LocalDateTime requestedOn;

    @Column(name = "approved")
    private Boolean approved; // null=pending

    @ManyToOne
    @JoinColumn(name = "action_by", referencedColumnName = "user_id")
    private User actionBy;

    @Column(name = "action_on")
    private LocalDateTime actionOn;

    @PrePersist
    protected void onCreate() {
        this.requestedOn = LocalDateTime.now();
    }
}

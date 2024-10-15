package com.omis.workshopManagementSystemOUSL.models.auditor_entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

@Getter
@Setter
@MappedSuperclass
@EntityListeners(AuditingEntityListener.class)
public abstract class AuditorEntity {

    @CreatedDate
    @Column(name = "created_on")
    private LocalDateTime createdOn;

    @CreatedBy
    @Column(name = "created_by", length = 50)
    private String createdBy;

    @LastModifiedDate
    @Column(name = "updated_on")
    private LocalDateTime updatedOn;

    @LastModifiedBy
    @Column(name = "updated_by", length = 50)
    private String updatedBy;

    @Column(name = "deleted_on")
    private LocalDateTime deletedOn;

    @Column(name = "deleted_by", length = 50)
    private String deletedBy;

    @Column(name = "is_deleted")
    private Boolean isDeleted = false;

    @PreUpdate
    @PrePersist
    public void beforeAnyUpdate() {
        if (isDeleted != null && isDeleted) {
            if (deletedBy == null) {
                deletedBy = "System";
            }
            if (getDeletedOn() == null) {
                deletedOn = LocalDateTime.now();
            }
        }

        if (createdOn != null) {
            if (createdBy == null) {
                createdBy = "System";
            }
        }

        if (updatedOn != null) {
            if (updatedBy == null) {
                updatedBy = "System";
            }
        }
    }
}

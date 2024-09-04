package com.omis.userManagementService.models;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.util.Set;

@Getter
@Setter
@Entity
@Table(name = "roleroute")
public class Roleroute extends AuditorEntity implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "roleid", nullable = false)
    private Role roleId;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "routeid", nullable = false)
    private Route routeId;

    @Column(name = "view")
    private Boolean View ;

    @Column(name = "add")
    private Boolean Add ;

    @Column(name = "edit")
    private Boolean Edit ;

    @Column(name = "delete")
    private Boolean Delete ;

    @Column(name = "active")
    private Boolean active;

}



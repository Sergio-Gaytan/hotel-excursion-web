package com.d288project.sergio.entities;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.util.Date;
import java.util.Set;

@Entity
@Table(name = "countries")
@Data

public class Country {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "country_id")
    private Long id;

    //Timestamp creation
    @Column(name = "create_date")
    @CreationTimestamp
    private Date Create_date;

    //Timestamp last updated
    @Column(name = "last_update")
    @UpdateTimestamp
    private Date last_update;

    //One country many divisions
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "country")
    private Set<Division> divisions;

    //Country names
    @Column(name = "country", nullable = false)
    private String country_name;

}

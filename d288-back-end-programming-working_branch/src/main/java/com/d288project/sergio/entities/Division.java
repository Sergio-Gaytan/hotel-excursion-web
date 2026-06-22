package com.d288project.sergio.entities;



import jakarta.persistence.*;

import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;


import java.util.Date;

import java.util.Set;

@Entity
@Table(name="divisions")
@Getter
@Setter

public class Division {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "division_id", nullable = false)
    private Long id;

    //division name
    @Column(name = "division", nullable = false)
    //@JsonProperty("division")
    private String division_name;

    //timestamp when record was created
    @Column(name = "create_date")
    @CreationTimestamp
    private Date create_date;

    //timestamp when record was last updated
    @Column(name = "last_update")
    @UpdateTimestamp
    private Date last_update;

    //Many divisions to one country
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "country_id", nullable = false, insertable = false, updatable = false)
    private Country country;

    //key for country id
    @Column(name = "country_id")
    private Long country_id;

    //one division may have many customers
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "division_id")
    private Set<Customer> customers;


}

package com.d288project.sergio.entities;


import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.util.Date;
import java.util.Set;

@Entity
@Table(name = "vacations")
@Data
public class Vacation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "vacation_id")
    private Long id;

    //Title of vacations
    @Column(name = "vacation_title")
    private String vacation_title;

    //Description of vacation
    @Column(name = "description")
    private String description;

    //vacation image url
    @Column(name = "image_url")
    private String image_URL;

    //price of the vacation
    @Column(name = "travel_fare_price")
    private BigDecimal travel_price;

    //Timestamp of creation
    @Column(name = "create_date")
    @CreationTimestamp
    private Date create_date;

    //Timestamp of last update
    @Column(name = "last_update")
    @UpdateTimestamp
    private Date last_update;

    //One vacation to many excursions
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "vacation", fetch = FetchType.LAZY)
    private Set<Excursion> excursions;

    //One vacation to many cart items
    // OneToMany(cascade = CascadeType.ALL, mappedBy = "vacation")
   // private Set<CartItem> cartItems;
}

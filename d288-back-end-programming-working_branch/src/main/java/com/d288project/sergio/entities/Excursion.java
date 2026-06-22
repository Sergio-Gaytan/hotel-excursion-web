package com.d288project.sergio.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.util.Date;
//import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "excursions")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Excursion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "excursion_id", nullable = false, updatable = false)
    private Long id;

    //Image URL for the excursion
    @Column(name = "image_url")
    private String image_URL;

    //excursion price
    @Column(name = "excursion_price")
    private BigDecimal excursion_price;

    //Title of the excursion
    @Column(name = "excursion_title")
    private String excursion_title;

    //Timestamp of last update
    @Column(name = "last_update")
    @UpdateTimestamp
    private Date last_update;

    //Timestamp of creation
    @Column(name = "create_date")
    @CreationTimestamp
    private Date create_date;

    //Many excursions to one vacation
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "vacation_id", nullable = false)
    private Vacation vacation;

    //10/8
    //ManyToMany
    //JoinTable(name = "excursion_cartitem",
            //joinColumns = @JoinColumn (name = "excursion_id"),
            //inverseJoinColumns = @JoinColumn(name = "cart_item_id"))
    //private Set<CartItem> cartItems = new HashSet<>();

    //Many excursions  can have many cart items
    @ManyToMany(mappedBy = "excursions")
    private Set<CartItem> cartitems;




}

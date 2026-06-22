package com.d288project.sergio.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.util.Date;
//import java.util.HashSet;
import java.util.Set;


@Entity
//@SuppressWarnings("SpellCheckingInspection")
@Table(name="cart_items")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CartItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "cart_item_id", nullable = false)
    private Long id;

    //Timestamp of last update
    @Column(name = "last_update")
    @UpdateTimestamp
    private Date last_update;

    //Many items to one vacation
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "vacation_id", nullable = false)
    private Vacation vacation;


    //10/8
    //@ManyToMany(mappedBy = "cartItems")

    //Many cart items can include many excursions
    @ManyToMany
    @JoinTable(name = "excursion_cartitem", joinColumns = @JoinColumn (name = "cart_item_id"), inverseJoinColumns = @JoinColumn(name = "excursion_id"))
    private Set<Excursion> excursions;

    //Many items belong to one cart
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cart_id")
    private Cart cart;

    //Timestamp for when the record was created
    @Column(name = "create_date")
    @CreationTimestamp
    private Date create_date;


}

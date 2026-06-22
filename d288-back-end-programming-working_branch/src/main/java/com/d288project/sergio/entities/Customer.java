package com.d288project.sergio.entities;


import jakarta.persistence.*;
import lombok.Data;
//import org.antlr.v4.runtime.misc.NotNull;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
//import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Date;
import java.util.Set;


@Data
@Entity
@Table(name = "customers")
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "customer_id")
    private Long id;

    //Customers first name

    @Column(name = "customer_first_name", nullable = false)
    private String firstName;

    //Customers last name

    @Column(name = "customer_last_name", nullable = false)
    private String lastName;

    //Customers phone Number
    @Column(name = "phone", nullable = false)
    private String phone;

    //Customers post code
    @Column(name = "postal_code", nullable = false)
    private String postal_code;

    //Customers address
    @Column(name = "address", nullable = false)
    private String address;

    //Many Customers to one Division
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "division_id")
    private Division division_id;

    @OneToMany(cascade = CascadeType.ALL, mappedBy = "customer")
    private Set<Cart> carts;

    //last update
    @Column(name = "last_update", nullable = false)
    @UpdateTimestamp
    private Date last_update;

    //Creation stamp
    @Column(name = "create_date", nullable = false)
    @CreationTimestamp
    private Date create_date;

    public void add(Cart cart) {
    }

    //Added 9/29
    public void addCart(Cart cart) {
        if (cart == null) return;
        if (carts.add(cart)) {           // only if not already present
            cart.setCustomer(this);      // set the back-reference
        }
    }

    public void removeCart(Cart cart) {
        if (cart == null) return;
        if (carts.remove(cart)) {
            cart.setCustomer(null);      // break the link
        }
    }
}

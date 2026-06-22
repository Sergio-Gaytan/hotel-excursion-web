package com.d288project.sergio.entities;
import jakarta.persistence.*;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.sql.Date;
import java.util.HashSet;
import java.util.Set;


@Entity
@Table(name = "carts")
@Data
@Getter
@Setter
public class Cart {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "cart_id", nullable = false)
    private Long id;

    //Order status(pending, ordered, canceled)
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private StatusType status;

    //tracking number for orders
    @Column(name = "order_tracking_number")
    private String orderTrackingNumber;

    //number of people
    @Column(name = "party_size")
    private Integer party_size;

    //total price of the package
    @Column(name = "package_price")
    private BigDecimal package_price;

    //record creation
    @Column(name = "create_date")
    @CreationTimestamp
    private Date create_date;

    //last updated
    @Column(name = "last_update")
    @UpdateTimestamp
    private Date last_update;

    //many carts belong to one customer
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id")
    private Customer customer;

    //One cart can have many items
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "cart", fetch = FetchType.LAZY)
    private Set<CartItem> cartItems;

    public void add(CartItem cartItem) {
        if (cartItem != null) {
            if (cartItems == null) {
                cartItems = new HashSet<>();
            }
            cartItems.add(cartItem);
            cartItem.setCart(this);
        }
    }


}

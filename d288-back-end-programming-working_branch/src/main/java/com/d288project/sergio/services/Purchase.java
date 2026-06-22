package com.d288project.sergio.services;

import com.d288project.sergio.entities.Cart;
import com.d288project.sergio.entities.CartItem;
import com.d288project.sergio.entities.Customer;


import lombok.Getter;
import lombok.Setter;

import java.util.Set;

@Setter
@Getter
public class Purchase {
    private Customer customer;
    private Cart cart;
    private Set<CartItem> cartItems;


}

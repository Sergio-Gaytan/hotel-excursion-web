package com.d288project.sergio.dao;


import com.d288project.sergio.entities.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.web.bind.annotation.CrossOrigin;
//import org.springframework.web.bind.annotation.RequestMapping;

//tells the front end to default to port 4200
@CrossOrigin("http://localhost:4200/")
@RepositoryRestResource(collectionResourceRel = "cartItem", path = "cartItem")
public interface CartItemRepository extends JpaRepository<CartItem, Long> {
}

package com.d288project.sergio.bootstrap;

import com.d288project.sergio.dao.CustomerRepository;
import com.d288project.sergio.dao.DivisionRepository;
import com.d288project.sergio.entities.Customer;
import com.d288project.sergio.entities.Division;

import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Component
@Order(1)
public class BootStrapData implements CommandLineRunner {

    private final CustomerRepository customerRepository;
    private final DivisionRepository divisionRepository;

    public BootStrapData(CustomerRepository customerRepository,
                         DivisionRepository divisionRepository) {
        this.customerRepository = customerRepository;
        this.divisionRepository = divisionRepository;
    }

    @Override
    public void run(String... args) {

        // Only seed if there are 0 or 1 customers (prevents duplicates/overwrites on restarts)
        long existingCount = customerRepository.count();
        if (existingCount > 1) {
            return;
        }

        // Use any existing Division (avoids FK problems).
        // If your app expects specific divisions, you can refine this lookup.
        Optional<Division> anyDivisionOpt = divisionRepository.findAll().stream().findFirst();
        if (anyDivisionOpt.isEmpty()) {
            // No divisions yet—skip seeding to avoid FK errors.
            // Add a log if you use a logger, or leave as-is.
            return;
        }
        Division division = anyDivisionOpt.get();

        List<Customer> seed = new ArrayList<>();

        Customer c1 = new Customer();
        c1.setFirstName("Ava");
        c1.setLastName("Lopez");
        c1.setPhone("555-0101");
        c1.setPostal_code("90001");
        c1.setAddress("123 Maple Ave");
        c1.setDivision_id(division); // field name is division_id, Lombok generates setDivision_id(...)

        Customer c2 = new Customer();
        c2.setFirstName("Noah");
        c2.setLastName("Kim");
        c2.setPhone("555-0102");
        c2.setPostal_code("90002");
        c2.setAddress("456 Oak Street");
        c2.setDivision_id(division);

        Customer c3 = new Customer();
        c3.setFirstName("Mia");
        c3.setLastName("Patel");
        c3.setPhone("555-0103");
        c3.setPostal_code("90003");
        c3.setAddress("789 Pine Road");
        c3.setDivision_id(division);

        Customer c4 = new Customer();
        c4.setFirstName("Liam");
        c4.setLastName("Nguyen");
        c4.setPhone("555-0104");
        c4.setPostal_code("90004");
        c4.setAddress("1010 Cedar Blvd");
        c4.setDivision_id(division);

        Customer c5 = new Customer();
        c5.setFirstName("Emma");
        c5.setLastName("Garcia");
        c5.setPhone("555-0105");
        c5.setPostal_code("90005");
        c5.setAddress("2020 Birch Ln");
        c5.setDivision_id(division);

        seed.add(c1);
        seed.add(c2);
        seed.add(c3);
        seed.add(c4);
        seed.add(c5);

        customerRepository.saveAll(seed);
    }
}

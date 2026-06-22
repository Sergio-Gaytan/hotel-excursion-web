package com.d288project.sergio.services;

import com.d288project.sergio.dao.CartRepository;
import com.d288project.sergio.dao.CustomerRepository;
import com.d288project.sergio.dao.VacationRepository;
import com.d288project.sergio.dao.ExcursionRepository;
import com.d288project.sergio.entities.*;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Service
public class CheckoutServiceImpl implements CheckoutService {

    private final CartRepository cartRepository;
    private final CustomerRepository customerRepository;
    private final VacationRepository vacationRepository;
    private final ExcursionRepository excursionRepository;

    public CheckoutServiceImpl(CartRepository cartRepository,
                               CustomerRepository customerRepository,
                               VacationRepository vacationRepository,
                               ExcursionRepository excursionRepository) {
        this.cartRepository = cartRepository;
        this.customerRepository = customerRepository;
        this.vacationRepository = vacationRepository;
        this.excursionRepository = excursionRepository;
    }

    @Override
    @jakarta.transaction.Transactional
    public PurchaseResponse placeOrder(Purchase purchase) {

        // ---------- guard checks (no exceptions, won’t break the link) ----------
        if (purchase == null || purchase.getCart() == null || purchase.getCustomer() == null) {
            return new PurchaseResponse("customer or cart can't be empty");
        }
        if (purchase.getCartItems() == null || purchase.getCartItems().isEmpty()) {
            return new PurchaseResponse("customer or cart can't be empty");
        }
        // -----------------------------------------------------------------------

        // 1) Build / hydrate Cart
        Cart cart = purchase.getCart();
        cart.setOrderTrackingNumber(java.util.UUID.randomUUID().toString());
        cart.setStatus(StatusType.ordered);

        // 2) Attach existing customer (managed reference)
        Long customerId = purchase.getCustomer().getId();
        if (customerId == null) {
            return new PurchaseResponse("customer or cart can't be empty");
        }
        Customer customerRef = customerRepository.getReferenceById(customerId);
        cart.setCustomer(customerRef);

        // 3) Attach items and replace transient relations with managed refs
        Set<CartItem> incomingItems = purchase.getCartItems();
        for (CartItem item : incomingItems) {
            item.setCart(cart);

            if (item.getVacation() != null && item.getVacation().getId() != null) {
                item.setVacation(vacationRepository.getReferenceById(item.getVacation().getId()));
            }

            if (item.getExcursions() != null && !item.getExcursions().isEmpty()) {
                java.util.Set<Excursion> managed = new java.util.HashSet<>();
                for (Excursion ex : item.getExcursions()) {
                    if (ex != null && ex.getId() != null) {
                        managed.add(excursionRepository.getReferenceById(ex.getId()));
                    }
                }
                item.setExcursions(managed);
            }
        }
        cart.setCartItems(incomingItems);

        // 4) Persist aggregate root (cascades to items)
        Cart saved = cartRepository.save(cart);

        // success -> return tracking number
        return new PurchaseResponse(saved.getOrderTrackingNumber());
    }
}

package com.d288project.sergio.services;


import lombok.Data;
import org.springframework.lang.NonNull;


@Data
public class PurchaseResponse {
    @NonNull
    private String orderTrackingNumber;
}

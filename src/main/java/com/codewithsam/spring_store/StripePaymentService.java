package com.codewithsam.spring_store;

import org.springframework.stereotype.Service;

@Service
public class StripePaymentService implements IPaymentService{
    @Override
    public void processPayment(int amount){
        System.out.println("STRIPE");
        System.out.println("Amount " + amount + " is processed");
    }
}

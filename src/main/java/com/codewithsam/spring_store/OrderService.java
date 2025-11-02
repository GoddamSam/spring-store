package com.codewithsam.spring_store;

import org.springframework.stereotype.Service;

@Service
public class OrderService {
    private IPaymentService _paymentService;

    public OrderService(IPaymentService paymentService){
        _paymentService = paymentService;
    }
    public void processOrder(){
        _paymentService.processPayment(10);
    }
}

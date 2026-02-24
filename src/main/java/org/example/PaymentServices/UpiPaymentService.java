package org.example.PaymentServices;

import org.springframework.stereotype.Component;

@Component
public class UpiPaymentService implements PaymentService{
    @Override
    public void pay(double amount) {
        System.out.println("Payment of "+amount +" is done through UPI Service.....");
    }
}

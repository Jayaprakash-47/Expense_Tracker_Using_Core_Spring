package org.example.PaymentServices;

import org.springframework.stereotype.Component;

@Component
public class DebitCardService implements PaymentService{
    @Override
    public void pay(double amount) {
        System.out.println("Payment of "+amount +" is done through Debit Card Service.....");
    }
}

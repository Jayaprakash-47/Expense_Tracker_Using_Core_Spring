package org.example.PaymentServices;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class CreditCardService implements PaymentService{
    @Override
    public void pay(double amount) {
        System.out.println("Payment of "+amount +" is done through CreditCard Service.....");
    }
}

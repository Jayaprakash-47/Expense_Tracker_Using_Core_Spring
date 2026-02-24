package org.example;

import org.example.PaymentServices.PaymentService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component(value="expTracker")
public class ExpenseTracker {
    public PaymentService ps;

    public ExpenseTracker(@Qualifier("upiPaymentService") PaymentService ps) {
        this.ps = ps;
    }

    public PaymentService getPs() {
        return ps;
    }

    public void setPs(PaymentService ps) {
        this.ps = ps;
    }

    public void payElectricityBill(double amount){
        System.out.println("Payment for Electricity...");
        ps.pay(amount);
    }
    public void payWaterBill(double amount){
        System.out.println("Payment for Water Bill...");
        ps.pay(amount);
    }
}

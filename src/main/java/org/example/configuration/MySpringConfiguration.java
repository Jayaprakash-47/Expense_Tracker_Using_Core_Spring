package org.example.configuration;

import org.example.ExpenseTracker;
import org.example.HelloService;
import org.example.PaymentServices.CreditCardService;
import org.example.PaymentServices.DebitCardService;
import org.example.PaymentServices.PaymentService;
import org.example.PaymentServices.UpiPaymentService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
@ComponentScan("org.example")
public class MySpringConfiguration {
//    @Bean
//    public String getMessage(){
//        return "Hi from Java Annotation/...";
//    }
//    @Bean
//    public HelloService getHelloService(String getMessage){
//        return new HelloService(getMessage);
//    }
//    @Bean
//    public UpiPaymentService upiPaymentService(){
//        return new UpiPaymentService();
//    }
//    @Bean
//    public DebitCardService debitPaymentService(){
//        return new DebitCardService();
//    }
//    @Bean
//    public CreditCardService creditPaymentService(){
//        return new CreditCardService();
//    }

//    @Bean
//    public PaymentService upipaymentService(){
//        return new UpiPaymentService();
//    }
//    @Bean
//    @Primary
//    public PaymentService creditpaymentService(){
//        return new CreditCardService();
//    }
//    @Bean
//    public PaymentService debitpaymentService(){
//        return new DebitCardService();
//    }
//
//    @Bean
//  public ExpenseTracker expenseTracker(PaymentService ps){
//        return new ExpenseTracker(ps);
//  }



}

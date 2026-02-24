package org.example;

import org.example.configuration.MySpringConfiguration;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        ApplicationContext ctxt=new AnnotationConfigApplicationContext(MySpringConfiguration.class);
//       HelloService hs=(HelloService) ctxt.getBean(HelloService.class);
//        HelloService hs=(HelloService) ctxt.getBean("getHelloService");
//        hs.sayHello();

//        UpiPaymentService us=(UpiPaymentService) ctxt.getBean("upiPaymentService");
//        us.pay(5022);
//        DebitCardService db=(DebitCardService) ctxt.getBean("debitPaymentService");
//        db.pay(5022);
//        CreditCardService cd=(CreditCardService) ctxt.getBean("creditPaymentService");
//        cd.pay(5022);
        ExpenseTracker es=(ExpenseTracker) ctxt.getBean("expTracker");
        es.payElectricityBill(500);
        es.payWaterBill(6000);

    }
}

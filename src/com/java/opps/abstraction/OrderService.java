package com.java.opps.abstraction;

public class OrderService {

    Payment payment;

    public OrderService(Payment payment) {
        this.payment = payment;
    }

    //    public boolean processesOrder(){
//        Payment payment = new Payment();
//        payment.pay(1000);
//        System.out.println("Order placed successfully..");
//        return true;
//
//    }

    public boolean processesOrder(double amount){

        return payment.pay(amount);

    }
}

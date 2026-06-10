package com.java.opps.abstraction;

public class UpiPayment extends Payment{

    @Override
    public boolean pay(double amount) {
        System.out.println("Payment done by Upi: " + amount);
        return true;
    }
}

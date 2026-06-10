package com.java.opps.abstraction;

public class DebitCardPayment extends Payment {

    @Override
    public boolean pay(double amount) {
        System.out.println("Payment done by debit card: " + amount);
        return true;
    }
}

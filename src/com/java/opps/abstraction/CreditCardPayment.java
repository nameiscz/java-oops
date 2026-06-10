package com.java.opps.abstraction;

public class CreditCardPayment extends Payment{

    @Override
    public boolean pay(double amount){
        System.out.println("Payment done by credit card: "+amount);
        return true;
    }
}

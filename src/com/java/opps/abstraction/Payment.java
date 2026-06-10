package com.java.opps.abstraction;

public class Payment {

    public boolean pay(double amount){
        System.out.println("Payment completed by using cash: "+amount);
        return true;
    }
}

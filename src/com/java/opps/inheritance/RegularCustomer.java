package com.java.opps.inheritance;

public class RegularCustomer extends Customer {
    String subscription;
    double discount;

    public RegularCustomer(int id, String name, long phoneNumber, String address, String gender, String subscription, double discount) {
        super(id, name, phoneNumber, address, gender);
        this.subscription = subscription;
        this.discount = discount;
    }
    public void displayRegularCustomerDetails(){
        displayCustomerDetails();
        System.out.println("subscription: "+subscription);
        System.out.println("Discout:"+discount);
    }
}

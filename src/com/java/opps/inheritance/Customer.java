package com.java.opps.inheritance;

public class Customer {
    int id;
    String name;
    long phoneNumber;
    String address;
    String gender;
    public static String company = "amazon";


    public Customer(int id, String name, long phoneNumber, String address, String gender) {
        this.id = id;
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.address = address;
        this.gender = gender;

    }

    public void displayCustomerDetails(){
        System.out.println("---------------------------------------------");
        System.out.println("Customer details".toUpperCase());
        System.out.println("---------------------------------------------");
        System.out.println("id: "+id);
        System.out.println("name: "+name);
        System.out.println("phoneNumber: "+phoneNumber);
        System.out.println("address: "+address);
        System.out.println("gender: "+gender);
        System.out.println("company: "+company);



    }
}

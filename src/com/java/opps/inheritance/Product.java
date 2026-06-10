package com.java.opps.inheritance;

public class Product {
    int id;
    String name;
    int maxRetailPrice;
    byte  discountPercentage;
    float rating;
    boolean isAvailable;
    String category;

    public Product(int id, String name, int maxRetailPrice, byte discountPercentage, float rating, boolean isAvailable, String category) {
        this.id = id;
        this.name = name;
        this.maxRetailPrice = maxRetailPrice;
        this.discountPercentage = discountPercentage;
        this.rating = rating;
        this.isAvailable = isAvailable;
        this.category = category;
    }
    public void displayDetails(){
        System.out.println("------------------------------------");
        System.out.println("Id: "+id);
        System.out.println("Name: "+name);
        System.out.println("MRP: "+maxRetailPrice);
        System.out.println("Discount Price: "+discountPercentage);
        System.out.println("Rating: "+rating);
        System.out.println("isAvailable: "+isAvailable);
        System.out.println("Category: "+category);
    }
}

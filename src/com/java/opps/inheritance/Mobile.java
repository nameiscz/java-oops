package com.java.opps.inheritance;

public class Mobile extends Product {
    int displaySize;
    int batteryCapacity;

    public Mobile(int id, String name, int maxRetailPrice, byte discountPercentage, float rating, boolean isAvailable,String category, int displaySize, int batteryCapacity) {
        super(id, name, maxRetailPrice, discountPercentage, rating, isAvailable, category);
        this.displaySize = displaySize;
        this.batteryCapacity = batteryCapacity;
    }
    @Override
    public void displayDetails(){
        super.displayDetails();
        System.out.println("displaySize: "+displaySize+"inch");
        System.out.println("batteryCapacity: "+batteryCapacity+"mh");
    }
}

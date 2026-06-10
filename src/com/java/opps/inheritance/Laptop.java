package com.java.opps.inheritance;

public class Laptop extends Product {
    int hardDiskSize;
    int ram;
    String operatingSystem;

    public Laptop(int id, String name, int maxRetailPrice, byte discountPercentage, float rating, boolean isAvailable,String category, int hardDiskSize, int ram, String operatingSystem) {
        super(id, name, maxRetailPrice, discountPercentage, rating, isAvailable, category);
        this.hardDiskSize = hardDiskSize;
        this.ram = ram;
        this.operatingSystem = operatingSystem;
    }
    @Override
    public void displayDetails(){
        super.displayDetails();
        System.out.println("HardDiskSize: "+hardDiskSize);
        System.out.println("Ram: "+ram);
        System.out.println("OperatingSystem: "+operatingSystem);
    }

}


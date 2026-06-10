package com.java.opps.interfaces;

public class Dell implements Laptop {


    @Override
    public void copy() {
        System.out.println(" dell copy code");
    }

    @Override
    public void paste() {
        System.out.println(" dell paste code");
    }

    @Override
    public void security() {
        System.out.println("dell copy security code");

    }

    @Override
    public void capture() {

        System.out.println("dell laptop capture");

    }

}



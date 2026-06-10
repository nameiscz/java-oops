package com.java.opps.interfaces;

public class Main {
    public static void main(String[] args){
        Macbook macbook = new Macbook();
        macbook.copy();
        macbook.paste();
        macbook.security();
        macbook.capture();
        Laptop.audio();
        System.out.println("-------------------------");

        Dell dell = new Dell();

        dell.capture();

    }

}

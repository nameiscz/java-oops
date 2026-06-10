package com.java.opps.interfaces;

public class Macbook implements Laptop { // implement keyword used  here//

    public Macbook() {
        System.out.println("it's on mac constructor");
    }

    @Override
    public void copy() {
        System.out.println("copy mac-book code");
    }

    @Override
    public void paste() {
        System.out.println("paste mac-book code");

    }

    @Override
    public void security() {
        System.out.println("security mac-book code");

    }

    @Override
    public void capture() {
        System.out.println("mac capture code");
    }

    //public void audio(){
        //System.out.println("mac audio code");

    // }
}

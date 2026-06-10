package com.java.opps.interfaces;

public interface Laptop {
    public void copy(); //Abstract method or no implementation//
    public void paste();
    public void security();

    public default void capture() {
        audio();// static methods call in normal cls method
        commonCode();
        System.out.println("camera capture photo");
    }
    public static void audio(){
        commonCode();
        System.out.println("audio code copy"); //here in static we can't call a cls method
    }
    private static void commonCode(){
        System.out.println("common code");
    }
}

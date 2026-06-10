package com.java.opps.abstraction;

import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("choose your payment mode");
        System.out.println("-> 1 : cash");
        System.out.println("-> 2 : Debit card");
        System.out.println("-> 3 : credit card");
        System.out.println("-> 4 : upi mode");
        System.out.println("Enter(1-4):");
        int choice = scanner.nextInt();

        switch (choice){
            case 1:
                Payment payment = new Payment();
                OrderService orderService = new OrderService(payment);
                System.out.println("Enter Amount: ");
                double amount = scanner.nextInt();
                if(orderService.processesOrder(amount));
                System.out.println("order processed by cash");

            case 2:
                DebitCardPayment debitCardPayment = new DebitCardPayment();
                OrderService orderService1 = new OrderService(debitCardPayment);
                System.out.println("Enter Amount: ");
                double amount1 = scanner.nextInt();
                if(orderService1.processesOrder(amount1));
                System.out.println("order processed by debit card");

            case 3:

                CreditCardPayment creditCardPayment = new CreditCardPayment();
                OrderService orderService2 = new OrderService(creditCardPayment);
                System.out.println("Enter Amount: ");
                double amount2 = scanner.nextInt();
                if(orderService2.processesOrder(amount2));
                System.out.println("order processed by credit card");

            case 4:
                    UpiPayment  upiPayment = new UpiPayment();
                    OrderService orderService3 = new OrderService(upiPayment);
                    System.out.println("Enter Amount: ");
                    double amount3 = scanner.nextInt();
                    if(orderService3.processesOrder(amount3));
                    System.out.println("order processed by upi");








        }

    }
}

package com.atm;

import java.util.Scanner;

public class MainClass {
    public static void main(String[] args) {
        AtmOperation atmoperation = new AtmOperation();
        Scanner sc = new Scanner(System.in);
        String pin = "4456";
        while (true) {
            System.out.println("enter the pin");
            String PinCode = sc.nextLine();
            if (PinCode.equals(pin)) {
                System.out.println("Pin Is Correct");
                while (true) {
                    System.out.println("the atm is provide below operation");
                    System.out.println("1. Balance check\n2. Deposit\n3. Withdraw\n4. Exit");
                    System.out.println("enter the operation ");
                    String operation = sc.nextLine();
                    if (operation.contains("1")) {
                        atmoperation.viewBalance();
                    } else if (operation.contains("2")) {
                        System.out.println("Enter The Amount");
                        Double amount = sc.nextDouble();
                        sc.nextLine();
                        atmoperation.depositAmount(amount);
                    } else if (operation.contains("3")) {
                        System.out.println("Enter The Amount");
                        Double amount = sc.nextDouble();
                        sc.nextLine();
                        atmoperation.withDrawAmount(amount);
                    } else if (operation.contains("4")) {
                        System.out.println("Thank You");
                        return;
                    }
                }
            } else {
                System.out.println("Incorrect Pin Try Again");
            }
        }
    }
}


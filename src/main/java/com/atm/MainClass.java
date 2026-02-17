package com.atm;

import java.util.Scanner;

public class MainClass {
    public static void main(String[] args) {
        AtmOperation atmoperation = new AtmOperation();
        String pin = "4456";
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the pin");
        String PinCode = sc.nextLine();
        if (PinCode.equals(pin)) {
            while(true) {
                System.out.println("the atm is provide below operation");
                System.out.println("1.Balance check\n 2.Deposit\n 3.Withdraw");
                System.out.println("enter the operation ");
                String operation = sc.nextLine();

                if (operation.contains("1")) {
                    atmoperation.viewBalance();
                } else if (operation.contains("2")) {
                    System.out.println("enter the amount");
                    Double amount = sc.nextDouble();
                    atmoperation.depositAmount(amount);
                } else if (operation.contains("3")) {
                    System.out.println("enter the amount");
                    Double amount = sc.nextDouble();
                    atmoperation.withDrawAmount(amount);


                }
            }
        }  else {
            System.out.println("pin is wrong");
        }

    }
    }

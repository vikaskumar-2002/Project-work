package com.atm;

public class AtmOperation {
    Atm atm = new Atm();

    public double viewBalance() {
        System.out.println("the balance is" + atm.getBalance());
        if (atm.getBalance() == null) {
            atm.setBalance(Double.valueOf("0"));
        }
        System.out.println("the balance is" + atm.getBalance());
        return atm.getBalance();

    }

    public void depositAmount(Double amount) {
        if (atm.getBalance() == null) {
            atm.setBalance(Double.valueOf(0));

        }
        atm.setBalance(atm.getBalance() + amount);
        viewBalance();
    }
        public void withDrawAmount (Double amount) {
            if (atm.getBalance() == null) {
                atm.setBalance(Double.valueOf("0"));

            }
            atm.setBalance(atm.getBalance() - amount);
            viewBalance();
        }
    }

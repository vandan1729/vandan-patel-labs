package com.vandan.lab4.ex1;

public class SavingsAccount extends Account {
    public static final double MINIMUM_BALANCE = 500.0;

    public SavingsAccount(String accNum, double balance) {
        super(accNum, balance);
    }

    @Override
    public boolean withdraw(double amount) {
        if (amount > 0 && (balance - amount) >= MINIMUM_BALANCE) {
            balance -= amount;
            return true;
        }
        return false;
    }
}

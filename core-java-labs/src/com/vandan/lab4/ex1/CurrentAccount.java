package com.vandan.lab4.ex1;

public class CurrentAccount extends Account {
    private double overdraftLimit;

    public CurrentAccount(String accNum, double balance, double overdraftLimit) {
        super(accNum, balance);
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public boolean withdraw(double amount) {
        if (amount > 0 && (balance + overdraftLimit) >= amount) {
            balance -= amount;
            return true;
        }
        return false;
    }
}

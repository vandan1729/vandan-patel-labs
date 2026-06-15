package com.vandan.lab4.ex1;

public class Exercise1 {
    public static void main(String[] args) {
        Account smith = new SavingsAccount("S001", 2000.0);
        Account kathy = new CurrentAccount("C001", 3000.0, 1000.0);

        smith.deposit(2000.0);
        boolean withdrew = kathy.withdraw(2000.0);

        System.out.println("Smith balance: " + smith.getBalance());
        System.out.println("Kathy withdrew success: " + withdrew + ", balance: " + kathy.getBalance());
    }
}

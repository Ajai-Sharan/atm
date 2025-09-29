package com.examp;

public class BankAccount {
    private String accountNumber;
    private double balance;

    public BankAccount(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public String getAccountNumber() { return accountNumber; }
    public double getBalance() { return balance; }

    public boolean debit(double amount) {
        if (amount > 0 && balance >= amount) {
            balance -= amount;
            System.out.println("Debited: " + amount + ". New balance: " + balance);
            return true;
        }
        return false;
    }

    public void credit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }
}
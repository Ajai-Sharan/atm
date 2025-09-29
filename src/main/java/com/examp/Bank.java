package com.examp;


public class Bank {
    public boolean authenticateUser(Card card, String pin) {
        System.out.println("Authenticating PIN...");
        return "1234".equals(pin);
    }

    public BankAccount getAccount(Card card) {
        return new BankAccount("123456789", 1000.00);
    }
}
package com.examp;


public class Deposit implements Transaction {
    private ATM atm;
    private BankAccount account;

    public Deposit(ATM atm, BankAccount account) {
        this.atm = atm;
        this.account = account;
    }

    @Override
    public void execute() {
        atm.getScreen().displayMessage("Deposit transaction completed.");
    }
}

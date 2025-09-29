package com.examp;


public class Withdrawal implements Transaction {
    private ATM atm;
    private BankAccount account;

    public Withdrawal(ATM atm, BankAccount account) {
        this.atm = atm;
        this.account = account;
    }

    @Override
    public void execute() {
        Screen screen = atm.getScreen();
        screen.displayMessage("Enter amount to withdraw: ");
        double amount = 100.00;

        if (account.debit(amount)) {
            atm.getCashDispenser().dispenseCash(amount);
        } else {
            screen.displayMessage("Insufficient funds or invalid amount.");
        }
    }
}
package com.examp;


public class StatementInquiry implements Transaction {
    private ATM atm;
    private BankAccount account;

    public StatementInquiry(ATM atm, BankAccount account) {
        this.atm = atm;
        this.account = account;
    }

    @Override
    public void execute() {
        atm.getScreen().displayMessage("Printing statement for account: " + account.getAccountNumber());
    }
}
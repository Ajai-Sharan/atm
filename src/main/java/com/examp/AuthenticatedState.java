package com.examp;


public class AuthenticatedState implements ATMState {
    @Override
    public void insertCard(ATM atm) {
        atm.getScreen().displayMessage("A transaction is already in progress.");
    }

    @Override
    public void ejectCard(ATM atm) {
        atm.getScreen().displayMessage("Card ejected. Thank you for banking with us.");
        atm.setState(new IdleState());
    }

    @Override
    public void enterPin(ATM atm, String pin) {
        atm.getScreen().displayMessage("PIN has already been entered.");
    }

    @Override
    public void selectTransaction(ATM atm, String choice) {
        Transaction transaction = TransactionFactory.createTransaction(choice, atm, atm.getCurrentAccount());
        if (transaction != null) {
            transaction.execute();
        } else {
            atm.getScreen().displayMessage("Invalid selection.");
        }
        ejectCard(atm);
    }
}
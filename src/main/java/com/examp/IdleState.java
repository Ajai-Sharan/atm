package com.examp;


public class IdleState implements ATMState {
    @Override
    public void insertCard(ATM atm) {
        atm.getScreen().displayMessage("Card inserted. Please enter your PIN.");
        atm.setState(new HasCardState());
    }

    @Override
    public void ejectCard(ATM atm) {
        atm.getScreen().displayMessage("No card to eject.");
    }

    @Override
    public void enterPin(ATM atm, String pin) {
        atm.getScreen().displayMessage("Please insert a card first.");
    }

    @Override
    public void selectTransaction(ATM atm, String choice) {
        atm.getScreen().displayMessage("Please insert a card first.");
    }
}

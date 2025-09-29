package com.examp;

public class HasCardState implements ATMState {
    @Override
    public void insertCard(ATM atm) {
        atm.getScreen().displayMessage("A card is already inserted.");
    }

    @Override
    public void ejectCard(ATM atm) {
        atm.getScreen().displayMessage("Card ejected. Thank you.");
        atm.setState(new IdleState());
    }

    @Override
    public void enterPin(ATM atm, String pin) {
        boolean isAuthenticated = atm.getBankService().authenticateUser(null, pin);
        if (isAuthenticated) {
            atm.getScreen().displayMessage("PIN accepted.");
            atm.setCurrentAccount(atm.getBankService().getAccount(null));
            atm.setState(new AuthenticatedState());
        } else {
            atm.getScreen().displayMessage("Invalid PIN. Card ejected.");
            atm.setState(new IdleState());
        }
    }

    @Override
    public void selectTransaction(ATM atm, String choice) {
        atm.getScreen().displayMessage("Please enter your PIN first.");
    }
}

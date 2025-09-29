package com.examp;

public interface ATMState {
    void insertCard(ATM atm);
    void ejectCard(ATM atm);
    void enterPin(ATM atm, String pin);
    void selectTransaction(ATM atm, String choice);
}
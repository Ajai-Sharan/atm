package com.examp;

public class Main {
    public static void main(String[] args) {
        ATM atm = new ATM();

        atm.getScreen().displayMessage("Welcome to the ATM!");

        // Simulate a successful transaction
        System.out.println("\n--- SIMULATING A SUCCESSFUL WITHDRAWAL ---");
        atm.insertCard();
        atm.enterPin("1234");
        atm.getScreen().displayMessage("Menu: 1=Withdraw, 2=Deposit, 3=Statement");
        atm.selectTransaction("1");

        System.out.println("\n--- SIMULATING AN INVALID PIN ---");
        atm.insertCard();
        atm.enterPin("9999");

        System.out.println("\n--- SIMULATING EJECTING CARD ---");
        atm.insertCard();
        atm.ejectCard();
    }
}
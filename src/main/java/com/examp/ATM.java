package com.examp;

public class ATM {
    private ATMState atmState;
    private CardReader cardReader;
    private Screen screen;
    private CashDispenser cashDispenser;
    private Bank bankService;
    private BankAccount currentAccount;

    public ATM() {
        this.cardReader = new CardReader();
        this.screen = new Screen();
        this.cashDispenser = new CashDispenser();
        this.bankService = new Bank();
        this.atmState = new IdleState();
    }

    public void insertCard() {
        atmState.insertCard(this);
    }

    public void ejectCard() {
        atmState.ejectCard(this);
    }

    public void enterPin(String pin) {
        atmState.enterPin(this, pin);
    }

    public void selectTransaction(String choice) {
        atmState.selectTransaction(this, choice);
    }


    public void setState(ATMState newState) {
        this.atmState = newState;
    }

    public Screen getScreen() { return screen; }
    public CashDispenser getCashDispenser() { return cashDispenser; }
    public Bank getBankService() { return bankService; }
    public BankAccount getCurrentAccount() { return currentAccount; }
    public void setCurrentAccount(BankAccount account) { this.currentAccount = account; }
}
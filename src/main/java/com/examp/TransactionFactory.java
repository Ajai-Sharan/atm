package com.examp;

public class TransactionFactory {
    public static Transaction createTransaction(String choice, ATM atm, BankAccount account) {
        switch (choice) {
            case "1":
                return new Withdrawal(atm, account);
            case "2":
                return new Deposit(atm, account);
            case "3":
                return new StatementInquiry(atm, account);
            default:
                return null;
        }
    }
}

package com.examp;

import java.util.Date;


public class Card {
    private final String cardNumber;
    private final Date expiryDate;
    private final String cardHolderName;

    public Card(String cardNumber, Date expiryDate, String cardHolderName) {
        this.cardNumber = cardNumber;
        this.expiryDate = expiryDate;
        this.cardHolderName = cardHolderName;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public Date getExpiryDate() {
        return expiryDate;
    }

    public String getCardHolderName() {
        return cardHolderName;
    }
}
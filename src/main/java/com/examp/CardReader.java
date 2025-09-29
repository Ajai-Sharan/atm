package com.examp;

import java.util.Date;
import java.util.Calendar;

public class CardReader {
    public Card readCard() {
        System.out.println("CARD READER: Card detected. Reading data...");

        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.YEAR, 3);
        Date expiryDate = cal.getTime();

        return new Card("1111222233334444", expiryDate, "Jane Doe");
    }
}
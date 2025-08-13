
package com.bank;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transaction {
    private final LocalDateTime timestamp;
    private final String type; // DEPOSIT, WITHDRAW, TRANSFER_OUT, TRANSFER_IN
    private final BigDecimal amount;
    private final BigDecimal balanceAfter;
    private final String note;

    public Transaction(String type, BigDecimal amount, BigDecimal balanceAfter, String note) {
        this.timestamp = LocalDateTime.now();
        this.type = type;
        this.amount = amount;
        this.balanceAfter = balanceAfter;
        this.note = note;
    }

    public String toString() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return String.format("%s | %-12s | Amount: %s | Balance: %s | %s",
                timestamp.format(fmt), type, amount.toPlainString(), balanceAfter.toPlainString(),
                (note == null ? "" : note));
    }
}


package com.bank;

import java.math.BigDecimal;

public class CurrentAccount extends Account {
    private final BigDecimal overdraftLimit;

    public CurrentAccount(String accountId, String holderName, BigDecimal openingBalance, BigDecimal overdraftLimit) {
        super(accountId, holderName, openingBalance);
        this.overdraftLimit = overdraftLimit == null ? BigDecimal.valueOf(1000) : overdraftLimit.abs();
    }

    @Override
    public void withdraw(BigDecimal amount) {
        requirePositive(amount, "Withdraw");
        BigDecimal projected = this.balance.subtract(amount);
        if (projected.compareTo(overdraftLimit.negate()) < 0) {
            throw new IllegalStateException("Withdrawal denied: exceeds overdraft limit " + overdraftLimit);
        }
        this.balance = projected;
        record("WITHDRAW", amount, "Current withdraw");
    }
}

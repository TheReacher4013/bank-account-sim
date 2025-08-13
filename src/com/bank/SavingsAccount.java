
package com.bank;

import java.math.BigDecimal;

public class SavingsAccount extends Account {
    private final BigDecimal minimumBalance;

    public SavingsAccount(String accountId, String holderName, BigDecimal openingBalance, BigDecimal minimumBalance) {
        super(accountId, holderName, openingBalance);
        this.minimumBalance = minimumBalance == null ? BigDecimal.valueOf(500) : minimumBalance;
    }

    @Override
    public void withdraw(BigDecimal amount) {
        requirePositive(amount, "Withdraw");
        BigDecimal projected = this.balance.subtract(amount);
        if (projected.compareTo(minimumBalance) < 0) {
            throw new IllegalStateException("Withdrawal denied: would drop below minimum balance " + minimumBalance);
        }
        this.balance = projected;
        record("WITHDRAW", amount, "Savings withdraw");
    }
}


package com.bank;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

public class Bank {
    private final Map<String, Account> accounts = new HashMap<>();

    public Account createSavings(String id, String name, BigDecimal opening, BigDecimal minBalance) {
        var acc = new SavingsAccount(id, name, opening, minBalance);
        accounts.put(id, acc);
        return acc;
    }

    public Account createCurrent(String id, String name, BigDecimal opening, BigDecimal overdraft) {
        var acc = new CurrentAccount(id, name, opening, overdraft);
        accounts.put(id, acc);
        return acc;
    }

    public Account get(String id) {
        var acc = accounts.get(id);
        if (acc == null) throw new IllegalArgumentException("Account not found: " + id);
        return acc;
    }

    public void transfer(String fromId, String toId, BigDecimal amount) {
        if (fromId.equals(toId)) throw new IllegalArgumentException("Cannot transfer to same account");
        Account from = get(fromId);
        Account to = get(toId);
        from.withdraw(amount);
        to.deposit(amount);
        // Simple notes are already captured by record() inside each method
        // For readability, add an extra record line
        // (Optional: could create dedicated TRANSFER types with dual record)
    }
}


package com.bank;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public abstract class Account {
    private final String accountId;
    private final String holderName;
    protected BigDecimal balance;
    private final List<Transaction> history = new ArrayList<>();

    public Account(String accountId, String holderName, BigDecimal openingBalance) {
        if (accountId == null || accountId.isBlank()) throw new IllegalArgumentException("accountId required");
        if (holderName == null || holderName.isBlank()) throw new IllegalArgumentException("holderName required");
        if (openingBalance == null) throw new IllegalArgumentException("openingBalance required");
        this.accountId = accountId;
        this.holderName = holderName;
        this.balance = openingBalance.max(BigDecimal.ZERO);
        record("DEPOSIT", this.balance, "Opening balance");
    }

    public String getAccountId() { return accountId; }
    public String getHolderName() { return holderName; }
    public BigDecimal getBalance() { return balance; }

    protected void record(String type, BigDecimal amount, String note) {
        history.add(new Transaction(type, amount, balance, note));
    }

    public void deposit(BigDecimal amount) {
        requirePositive(amount, "Deposit");
        this.balance = this.balance.add(amount);
        record("DEPOSIT", amount, "Deposit");
    }

    public abstract void withdraw(BigDecimal amount);

    protected void requirePositive(BigDecimal amount, String label) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(label + " amount must be positive");
        }
    }

    public List<Transaction> getHistory() {
        return new ArrayList<>(history);
    }

    public void printStatement() {
        System.out.println("Statement for " + holderName + " (" + accountId + ")");
        for (Transaction t : history) {
            System.out.println(t);
        }
        System.out.println("Current Balance: " + balance.toPlainString());
    }

    @Override
    public String toString() {
        return "Account{id='%s', holder='%s', balance=%s}".formatted(accountId, holderName, balance.toPlainString());
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Account)) return false;
        Account account = (Account) o;
        return Objects.equals(accountId, account.accountId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(accountId);
    }
}

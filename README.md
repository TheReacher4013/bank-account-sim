
# Bank Account Simulation (Java)

A small console app that simulates basic bank operations using Java OOP: create accounts, deposit, withdraw, transfer, and print statements. Built to practice classes, inheritance, method overriding, encapsulation, and runtime polymorphism.

## Features
- Account base class with balance and transaction history
- SavingsAccount (minimum balance rule)
- CurrentAccount (overdraft limit)
- Deposit, Withdraw, Transfer operations
- Transaction statements with timestamps
- Simple console menu to try it out

## Project Structure
```
bank-account-sim/
  ├─ src/
  │   └─ com/bank/
  │       ├─ Main.java
  │       ├─ Bank.java
  │       ├─ Account.java
  │       ├─ SavingsAccount.java
  │       ├─ CurrentAccount.java
  │       └─ Transaction.java
  └─ README.md
```

## How to Run (javac/java)
1. Open a terminal at the project root (`bank-account-sim`).
2. Compile:
   ```bash
   javac -d out $(find ./src -name "*.java")
   ```
3. Run:
   ```bash
   java -cp out com.bank.Main
   ```

## Quick Demo
- Create a Savings account
- Deposit 1000
- Withdraw 200
- Print statement
- Transfer to another account

## Notes
- Money uses `BigDecimal` to avoid floating‑point issues.
- `SavingsAccount` enforces a minimum balance.
- `CurrentAccount` allows going negative up to an overdraft limit.
- Methods are validated and throw clear exceptions with messages.

## Interview Q&A (short)
- Inheritance: A class can acquire properties/behaviors of another class. Here, `SavingsAccount` and `CurrentAccount` extend `Account`.
- `this` keyword: Refers to the current object. Used to disambiguate fields and call instance methods.
- Overriding vs Overloading: Overriding changes behavior in a subclass (e.g., `withdraw`). Overloading is same method name with different parameters.
- Object instantiation: Creating an instance with `new ClassName(...)`.
- Single vs multiple inheritance: Java supports single inheritance for classes (a class extends one class). Multiple is via interfaces.
- Encapsulation: Keeping fields private and exposing behavior via methods, validating state (e.g., deposit/withdraw).
- Constructor overloading: Multiple constructors with different parameter lists.
- Can we override static methods? Static methods are hidden, not overridden.
- Runtime polymorphism: A `Bank` may store `Account` references that point to `SavingsAccount` or `CurrentAccount` and call the right `withdraw` at runtime.
- Class vs object: Class is a blueprint; object is an instance of that blueprint.

## License
MIT

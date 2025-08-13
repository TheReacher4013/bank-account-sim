
package com.bank;

import java.math.BigDecimal;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Bank bank = new Bank();

        // Sample data
        bank.createSavings("S-1001", "Alice", new BigDecimal("1500"), new BigDecimal("500"));
        bank.createCurrent("C-2001", "Bob", new BigDecimal("500"), new BigDecimal("1000"));

        Scanner sc = new Scanner(System.in);
        System.out.println("Bank Account Simulation");
        while (true) {
            System.out.println("\nMenu:");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Transfer");
            System.out.println("4. Print Statement");
            System.out.println("5. Show Balance");
            System.out.println("0. Exit");
            System.out.print("Choose: ");
            String choice = sc.nextLine().trim();
            try {
                switch (choice) {
                    case "1": {
                        System.out.print("Account ID: ");
                        String id = sc.nextLine().trim();
                        System.out.print("Amount: ");
                        BigDecimal amt = new BigDecimal(sc.nextLine().trim());
                        bank.get(id).deposit(amt);
                        System.out.println("Deposited.");
                        break;
                    }
                    case "2": {
                        System.out.print("Account ID: ");
                        String id = sc.nextLine().trim();
                        System.out.print("Amount: ");
                        BigDecimal amt = new BigDecimal(sc.nextLine().trim());
                        bank.get(id).withdraw(amt);
                        System.out.println("Withdrawn.");
                        break;
                    }
                    case "3": {
                        System.out.print("From Account ID: ");
                        String from = sc.nextLine().trim();
                        System.out.print("To Account ID: ");
                        String to = sc.nextLine().trim();
                        System.out.print("Amount: ");
                        BigDecimal amt = new BigDecimal(sc.nextLine().trim());
                        bank.transfer(from, to, amt);
                        System.out.println("Transferred.");
                        break;
                    }
                    case "4": {
                        System.out.print("Account ID: ");
                        String id = sc.nextLine().trim();
                        bank.get(id).printStatement();
                        break;
                    }
                    case "5": {
                        System.out.print("Account ID: ");
                        String id = sc.nextLine().trim();
                        System.out.println("Balance: " + bank.get(id).getBalance().toPlainString());
                        break;
                    }
                    case "0":
                        System.out.println("Goodbye.");
                        sc.close();
                        return;
                    default:
                        System.out.println("Invalid choice");
                }
            } catch (Exception ex) {
                System.out.println("Error: " + ex.getMessage());
            }
        }
    }
}

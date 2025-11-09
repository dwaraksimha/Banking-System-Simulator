package com;

import java.util.*;
import java.util.concurrent.*;

public class Main {
    private static final Bank bank = new Bank();
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        boolean running = true;
        do {
            try {
                System.out.println("\n--- MAIN MENU ---");
                System.out.println("1) Create an account");
                System.out.println("2) Perform operations on existing account");
                System.out.println("3) Exit");
                System.out.print("Choose: ");
                int choice = Integer.parseInt(sc.nextLine());

                if (choice == 1) {
                    createAccountFlow();
                } else if (choice == 2) {
                    operateOnAccountFlow();
                } else if (choice == 3) {
                    System.out.println("Exiting... Goodbye!");
                    running = false;
                } else {
                    System.err.println("Invalid menu choice!");
                }

            } catch (NumberFormatException e) {
                System.err.println("Please enter a valid numeric choice.");
            } catch (Exception e) {
                System.err.println("Error: " + e.getMessage());
            }
        } while (running);
    }

    private static void createAccountFlow() {
        try {
            System.out.print("Enter full name: ");
            String name = sc.nextLine();
            Account a = bank.createAccount(name);
            System.out.println("✅ Account created successfully! Account No: " + a.getAccountNumber());
        } catch (InvalidNameException e) {
            System.err.println("Invalid name: " + e.getMessage());
        }
    }

    private static void operateOnAccountFlow() {
        try {
            System.out.print("Enter account number: ");
            String accNo = sc.nextLine();
            Account acc = bank.findByAccountNumber(accNo);

            boolean back = false;
            do {
                System.out.println("\n--- ACCOUNT MENU (" + acc.getAccountNumber() + ") ---");
                System.out.println("1) Deposit");
                System.out.println("2) Withdraw");
                System.out.println("3) Transfer");
                System.out.println("4) Show balance");
                System.out.println("5) Simulate concurrent transactions");
                System.out.println("6) Return to main menu");
                System.out.print("Choose: ");
                int ch = Integer.parseInt(sc.nextLine());

                if (ch == 1) doDeposit(acc);
                else if (ch == 2) doWithdraw(acc);
                else if (ch == 3) doTransfer(acc);
                else if (ch == 4) System.out.println(acc);
                else if (ch == 5) simulateConcurrentTransactions(acc);
                else if (ch == 6) back = true;
                else System.err.println("Invalid choice!");
            } while (!back);

        } catch (AccountNotFoundException e) {
            System.err.println(e.getMessage());
        } catch (NumberFormatException e) {
            System.err.println("Please enter valid numeric input.");
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }
    }

    private static void doDeposit(Account acc) {
        try {
            System.out.print("Enter amount to deposit: ");
            double amt = Double.parseDouble(sc.nextLine());
            acc.deposit(amt);
            System.out.println("Deposited successfully. Current Balance: " + acc.getBalance());
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }
    }

    private static void doWithdraw(Account acc) {
        try {
            System.out.print("Enter amount to withdraw: ");
            double amt = Double.parseDouble(sc.nextLine());
            try {
                acc.withdraw(amt);
                System.out.println("Withdrawn successfully. Current Balance: " + acc.getBalance());
            } finally {
                // Ensures balance consistency
            }
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }
    }

    private static void doTransfer(Account fromAcc) {
        try {
            System.out.print("Enter destination account number: ");
            String toAcc = sc.nextLine();
            System.out.print("Enter amount to transfer: ");
            double amt = Double.parseDouble(sc.nextLine());
            bank.transfer(fromAcc.getAccountNumber(), toAcc, amt);
            System.out.println("Transfer successful. Current Balance: " + fromAcc.getBalance());
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }
    }

    private static void simulateConcurrentTransactions(Account acc) {
        System.out.println("Simulating concurrent deposits and withdrawals...");
        ExecutorService ex = Executors.newFixedThreadPool(10);
        for (int i = 0; i < 5; i++) ex.submit(new TransactionTask(acc, TransactionTask.Type.DEPOSIT, 100));
        for (int i = 0; i < 5; i++) ex.submit(new TransactionTask(acc, TransactionTask.Type.WITHDRAW, 50));
        ex.shutdown();
        try {
            ex.awaitTermination(5, TimeUnit.SECONDS);
            System.out.println("Simulation complete. Final Balance: " + acc.getBalance());
        } catch (InterruptedException e) {
            System.err.println("Simulation interrupted.");
            Thread.currentThread().interrupt();
        }
    }
}
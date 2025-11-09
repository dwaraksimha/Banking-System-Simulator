package com;

import java.util.concurrent.atomic.AtomicLong;

abstract class Account {
    private static final AtomicLong COUNTER = new AtomicLong(1000);

    private final String accountNumber;
    private final String holderName;
    protected double balance;

    protected Account(String holderName) throws InvalidNameException {
        if (holderName == null || holderName.trim().isEmpty())
            throw new InvalidNameException("Name cannot be empty");
        this.holderName = holderName.trim();
        this.accountNumber = generateAccountNumber(this.holderName);
        this.balance = 0.0;
    }

  

	private String generateAccountNumber(String name) {
        String initials = name.split("\\s+")[0].substring(0, 1).toUpperCase();
        if (name.trim().contains(" ")) {
            String[] parts = name.trim().split("\\s+");
            initials = (parts[0].substring(0,1) + parts[parts.length-1].substring(0,1)).toUpperCase();
        }
        long seq = COUNTER.getAndIncrement();
        return initials + String.format("%04d", seq);
    }

    public String getAccountNumber() { return accountNumber; }
    public String getHolderName() { return holderName; }

    public synchronized void deposit(double amount) throws InvalidAmountException {
        if (amount <= 0) throw new InvalidAmountException("Deposit amount must be greater than zero.");
        balance += amount;
    }

    public synchronized void withdraw(double amount) throws InvalidAmountException, InsufficientBalanceException {
        if (amount <= 0) throw new InvalidAmountException("Withdrawal amount must be greater than zero.");
        if (amount > balance) throw new InsufficientBalanceException("Insufficient balance.");
        balance -= amount;
    }

    public synchronized double getBalance() { return balance; }

    @Override
    public String toString() {
        return String.format("Account[%s] - %s - Balance: %.2f", accountNumber, holderName, balance);
    }
}


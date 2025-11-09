package com;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

class Bank {
    private final Map<String, Account> accounts = new ConcurrentHashMap<>();

    public Account createAccount(String name) throws InvalidNameException {
        SavingsAccount acc = new SavingsAccount(name);
        accounts.put(acc.getAccountNumber(), acc);
        return acc;
    }

    public Account findByAccountNumber(String accNo) throws AccountNotFoundException {
        Account a = accounts.get(accNo);
        if (a == null) throw new AccountNotFoundException("Account not found: " + accNo);
        return a;
    }

    public List<Account> searchByName(String namePart) {
        return accounts.values().stream()
                .filter(a -> a.getHolderName().toLowerCase().contains(namePart.toLowerCase()))
                .collect(Collectors.toList());
    }

    public void transfer(String fromAcc, String toAcc, double amount)
            throws AccountNotFoundException, InvalidAmountException, InsufficientBalanceException {
        Account src = findByAccountNumber(fromAcc);
        Account dst = findByAccountNumber(toAcc);
        if (src == dst) throw new InvalidAmountException("Cannot transfer to same account.");

        Account first = src.getAccountNumber().compareTo(dst.getAccountNumber()) < 0 ? src : dst;
        Account second = (first == src) ? dst : src;

        synchronized (first) {
            synchronized (second) {
                src.withdraw(amount);
                dst.deposit(amount);
            }
        }
    }

    public Collection<Account> getAllAccounts() { return accounts.values(); }
}

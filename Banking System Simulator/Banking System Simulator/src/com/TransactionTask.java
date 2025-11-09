package com;
class TransactionTask implements Runnable {
    public enum Type { DEPOSIT, WITHDRAW }

    private final Account account;
    private final Type type;
    private final double amount;

    public TransactionTask(Account account, Type type, double amount) {
        this.account = account;
        this.type = type;
        this.amount = amount;
    }

    @Override
    public void run() {
        try {
            if (type == Type.DEPOSIT) {
                account.deposit(amount);
                System.out.println(Thread.currentThread().getName() + " deposited " + amount);
            } else {
                account.withdraw(amount);
                System.out.println(Thread.currentThread().getName() + " withdrew " + amount);
            }
        } catch (Exception e) {
            System.err.println(Thread.currentThread().getName() + " failed: " + e.getMessage());
        }
    }
}
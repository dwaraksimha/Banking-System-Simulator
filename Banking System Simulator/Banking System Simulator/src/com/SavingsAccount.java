package com;

//File: SavingsAccount.java
class SavingsAccount extends Account {
    private double interestRate;

    public SavingsAccount(String holderName) throws InvalidNameException {
        super(holderName);
        this.interestRate = 0.03;
    }

    public void setInterestRate(double rate) { this.interestRate = rate; }
    public double getInterestRate() { return interestRate; }
}


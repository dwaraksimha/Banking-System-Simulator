package com;


// ----------------------------------------------
class InvalidNameException extends Exception {
    public InvalidNameException(String message) { super(message); }
}

class InvalidAmountException extends Exception {
    public InvalidAmountException(String message) { super(message); }
}

class InsufficientBalanceException extends Exception {
    public InsufficientBalanceException(String message) { super(message); }
}

class AccountNotFoundException extends Exception {
    public AccountNotFoundException(String message) { super(message); }
}

class InvalidMenuChoiceException extends Exception {
    public InvalidMenuChoiceException(String message) { super(message); }
}


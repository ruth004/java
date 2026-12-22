package BankApp.exception.bankapp;

    public class InsufficientFundsException extends RuntimeException{
        public InsufficientFundsException(String message){
            super(message);
        }
    }


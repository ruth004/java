package BankApp.exception.bankapp;

    public class InvalidPinException extends RuntimeException {
        public InvalidPinException(String message) {
            super(message);

        }
    }
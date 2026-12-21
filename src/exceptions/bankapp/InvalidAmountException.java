package exceptions.bankapp;

public class InvalidAmountException extends RuntimeException{
    public InvalidAmountException (String message){
        super(message);
    }
}

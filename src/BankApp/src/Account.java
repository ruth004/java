package BankApp.src;

import BankApp.exception.bankapp.InsufficientFundsException;
import BankApp.exception.bankapp.InvalidAmountException;

public class Account {
    private String accountName;
    private int  accountNumber = 1001;
    private int  accountPin;
    private int  accountBalance = 0;

    public Account(String accountName, int accountNumber, int accountPin, int accountBalance) {
        this.accountName = accountName;
        this.accountNumber = accountNumber;
        this.accountPin = accountPin;
        this.accountBalance = accountBalance;
    }

    public void setAccountName(String accountName){

        this.accountName = accountName;
    }

    public String getAccountName(){

        return this.accountName;
    }

    public int getBalance() {

        return this.accountBalance;
    }

    public int getAccountNumber() {
        return this.accountNumber;

    }

    public void setAccountPin(int pin)
    {
        this.accountPin = pin;
    }

    public int getAccountPin(){

        return this.accountPin;
    }

    public int accountDeposit(int amount){

        if(amount <= 0) {
            throw new InvalidAmountException("invalid deposit amount");
        }

            accountBalance = accountBalance + amount;

        return accountBalance;
    }

    public void withdraw(int amount) {

        if(amount <=0){
            throw new InvalidAmountException("Invalid Withdrawal amount");
        }
        if(amount > accountBalance) {
            throw new InsufficientFundsException("Insufficientfunds");
        }
            accountBalance = accountBalance - amount;

        }


        }




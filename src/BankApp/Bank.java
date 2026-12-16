package BankApp;

import java.util.ArrayList;
import java.util.Random;

public class Bank {
    private String name;
    private String branch;
    private ArrayList<Account> accounts = new ArrayList<>();

    public int registerAccount(String accountName, int accountPin) {
        Random random = new Random();
        int number = random.nextInt(1, 11);
        Account account = new Account(accountName, number, accountPin, 0);
        this.accounts.add(account);
        return number;

    }
    public String depositInToAnAccount(int accountnumber,int amount){
        for(int number = 0; number < accounts.size(); number++){
           if(this.accounts.get(number).getAccountNumber() == accountnumber){
               this.accounts.get(number).accountDeposit(amount);
               return "successful";
           }else {
               return "unsuccessful";
           }
        }
        return null;
    }

    public String withdraw(int accountnumber,int accountpin) {

        for (int count = 0; count < accounts.size(); count++) {

            if (this.accounts.get(count).getAccountNumber() == accountnumber) {
                if (this.accounts.get(count).getAccountPin() == accountpin) {
                    int amount = 0;
                    this.accounts.get(count).withdraw(amount);
                    return "successful";

                }
            } else {
                return "unsuccessful";

            }
        }
        return null;
    }

    public String deleteAccount(int accountnumber) {

        for (int count = 0; count < accounts.size(); count++) {

            if (accounts.get(count).getAccountNumber() == accountnumber) {

                accounts.remove(count);

                return "Account deleted successfully";
            }
        }

        return "Account not found";
    }

    public int checkBalance(int accountnumber, int accountPin) {
        int balance = 0;
        for (int count = 0; count < accounts.size(); count++) {

            if (accounts.get(count).getAccountNumber() == accountnumber) {

                if (accounts.get(count).getAccountPin() == accountPin) {

                   return balance = accounts.get(count).getBalance();
                }
            }
        }

        return balance;
    }


    }








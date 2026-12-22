package BankApp.src;

import java.util.Scanner;

    public class ATM {
        public static void main(String[] args) {
            Scanner input = new Scanner(System.in);
            Bank bank = new Bank();
            boolean run = true;


            while(run) {
                message();
                System.out.print("Enter choice");
                int userInput = input.nextInt();
                switch (userInput) {
                    case 1:

                        System.out.println("Enter Your Name");
                        String userName = input.nextLine();

                        input.nextLine();

                        System.out.println("Enter Your Pin");
                        int userPin = input.nextInt();

                        input.nextLine();

                        int registeredAccountNumber = bank.registerAccount(userName, userPin);
                        System.out.println("Account created successfully!");
                        System.out.println("Your Account Number: " + registeredAccountNumber);

                        break;

                    case 2:

                        System.out.println("Enter Account Number");
                        int accountNumber = input.nextInt();

                        System.out.println("Enter Amount to Deposit");
                        int depositAmount = input.nextInt();

                        System.out.println(bank.depositInToAnAccount(accountNumber, depositAmount));

                        break;

                    case 3:

                        System.out.println("Enter Account Number");
                        int withdrawAccountNumber = input.nextInt();

                        System.out.println("Enter Amount to Withdraw");
                        int withdrawal = input.nextInt();

                        System.out.println("Enter pin");
                        int pin = input.nextInt();

                        System.out.println(bank.withdraw(withdrawAccountNumber, withdrawal, pin));

                        break;

                    case 4:

                        System.out.println("Enter Account Number");
                        int checkAccountNumber = input.nextInt();

                        System.out.println("Enter pin");
                        int getAccountPin = input.nextInt();

                        System.out.println(bank.checkBalance(checkAccountNumber, getAccountPin));

                        break;

                    case 5:

                        System.out.println("Enter Account Number");
                        int deleteAccountNumber = input.nextInt();

                        System.out.println(bank.deleteAccount(deleteAccountNumber));

                        break;

                    case 6:
                        System.out.println("Thank you for using this service");
                        run = false;


                    default:
                        System.out.println("Invalid choice");
                }

            }

//            input.close();
        }

        public static void message(){
            String message = """
                    1. Register,
                    2. Deposit,
                    3. Withdraw,
                    4. Check balance,
                    5. Delete Account,
                    6. Exit
                    """;
            System.out.println(message);

        }

    }





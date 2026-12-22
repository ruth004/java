package BankApp.test;

import BankApp.src.Bank;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class BankTest {

        @Test
        public void testRegisterAccountReturnsAccountNumber() {
            Bank bank = new Bank();
            int accountNumber = bank.registerAccount("Ada", 1234);

            Assertions.assertTrue(accountNumber >= 1 && accountNumber <= 10);
        }

        @Test
        public void testRegisterAccountCanCheckBalanceAfterRegister() {
            Bank bank = new Bank();
            int accountNumber = bank.registerAccount("Ada", 1234);

            Assertions.assertEquals(0, bank.checkBalance(accountNumber, 1234));
        }


        @Test
        public void testDepositIntoAccountIsSuccessful() {
            Bank bank = new Bank();
            int accountNumber = bank.registerAccount("Ada", 1234);

            String result = bank.depositInToAnAccount(accountNumber, 5000);

            Assertions.assertEquals("successful", result);
            Assertions.assertEquals(5000, bank.checkBalance(accountNumber, 1234));
        }

        @Test
        public void testDepositIntoWrongAccountIsUnsuccessful() {
            Bank bank = new Bank();
            bank.registerAccount("Ada", 1234);

            String result = bank.depositInToAnAccount(999, 5000);

            Assertions.assertEquals("unsuccessful", result);
        }
        @Test
        public void testWithdrawWithCorrectPinIsSuccessful() {
            Bank bank = new Bank();
            int accountNumber = bank.registerAccount("Ada", 1234);
            bank.depositInToAnAccount(accountNumber, 5000);

            String result = bank.withdraw(accountNumber, 1234, 600);

            Assertions.assertEquals("successful", result);
        }

        @Test
        public void testWithdrawWithWrongPinIsNotSuccessful() {
            Bank bank = new Bank();
            int accountNumber = bank.registerAccount("Ada", 1234);
            bank.depositInToAnAccount(accountNumber, 5000);

            String result = bank.withdraw(accountNumber, 9999, 700);

            Assertions.assertNotEquals("successful", result);
        }

        @Test
        public void testDeleteExistingAccount() {
            Bank bank = new Bank();
            int accountNumber = bank.registerAccount("Ada", 1234);

            String result = bank.deleteAccount(accountNumber);

            Assertions.assertEquals("Account deleted successfully", result);
        }

        @Test
        public void testDeleteNonExistingAccount() {
            Bank bank = new Bank();
            bank.registerAccount("Ada", 1234);

            String result = bank.deleteAccount(999);

            Assertions.assertEquals("Account not found", result);
        }

        @Test
        public void testCheckBalanceWithCorrectPin() {
            Bank bank = new Bank();
            int accountNumber = bank.registerAccount("Ada", 1234);
            bank.depositInToAnAccount(accountNumber, 2000);

            Assertions.assertEquals(2000, bank.checkBalance(accountNumber, 1234));
        }

        @Test
        public void testCheckBalanceWithWrongPinReturnsZero() {
            Bank bank = new Bank();
            int accountNumber = bank.registerAccount("Ada", 1234);
            bank.depositInToAnAccount(accountNumber, 2000);

            Assertions.assertEquals(0, bank.checkBalance(accountNumber, 9999));
        }
    }


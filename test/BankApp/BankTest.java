package BankApp;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class BankTest {

        @Test
        public void testRegisterAccountReturnsAccountNumber() {
            Bank bank = new Bank();
            int accountNumber = bank.registerAccount("Ada", 1234);

            assertTrue(accountNumber >= 1 && accountNumber <= 10);
        }

        @Test
        public void testRegisterAccountCanCheckBalanceAfterRegister() {
            Bank bank = new Bank();
            int accountNumber = bank.registerAccount("Ada", 1234);

            assertEquals(0, bank.checkBalance(accountNumber, 1234));
        }


        @Test
        public void testDepositIntoAccountIsSuccessful() {
            Bank bank = new Bank();
            int accountNumber = bank.registerAccount("Ada", 1234);

            String result = bank.depositInToAnAccount(accountNumber, 5000);

            assertEquals("successful", result);
            assertEquals(5000, bank.checkBalance(accountNumber, 1234));
        }

        @Test
        public void testDepositIntoWrongAccountIsUnsuccessful() {
            Bank bank = new Bank();
            bank.registerAccount("Ada", 1234);

            String result = bank.depositInToAnAccount(999, 5000);

            assertEquals("unsuccessful", result);
        }
        @Test
        public void testWithdrawWithCorrectPinIsSuccessful() {
            Bank bank = new Bank();
            int accountNumber = bank.registerAccount("Ada", 1234);
            bank.depositInToAnAccount(accountNumber, 5000);

            String result = bank.withdraw(accountNumber, 1234, 600);

            assertEquals("successful", result);
        }

        @Test
        public void testWithdrawWithWrongPinIsNotSuccessful() {
            Bank bank = new Bank();
            int accountNumber = bank.registerAccount("Ada", 1234);
            bank.depositInToAnAccount(accountNumber, 5000);

            String result = bank.withdraw(accountNumber, 9999, 700);

            assertNotEquals("successful", result);
        }

        @Test
        public void testDeleteExistingAccount() {
            Bank bank = new Bank();
            int accountNumber = bank.registerAccount("Ada", 1234);

            String result = bank.deleteAccount(accountNumber);

            assertEquals("Account deleted successfully", result);
        }

        @Test
        public void testDeleteNonExistingAccount() {
            Bank bank = new Bank();
            bank.registerAccount("Ada", 1234);

            String result = bank.deleteAccount(999);

            assertEquals("Account not found", result);
        }

        @Test
        public void testCheckBalanceWithCorrectPin() {
            Bank bank = new Bank();
            int accountNumber = bank.registerAccount("Ada", 1234);
            bank.depositInToAnAccount(accountNumber, 2000);

            assertEquals(2000, bank.checkBalance(accountNumber, 1234));
        }

        @Test
        public void testCheckBalanceWithWrongPinReturnsZero() {
            Bank bank = new Bank();
            int accountNumber = bank.registerAccount("Ada", 1234);
            bank.depositInToAnAccount(accountNumber, 2000);

            assertEquals(0, bank.checkBalance(accountNumber, 9999));
        }
    }


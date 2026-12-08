package atu.git.ie;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;



public class AccountTest {





    private Account account;

    // Create a fresh account before each test
    @BeforeEach
    void setUp() {
        account = new Account("Alice", 1000);
    }

    // Test account creation
    @Test
    void testAccountConstructor() {
        assertEquals("Alice", account.getAccountHolder());
        assertEquals(1000.0, account.getBalance(), 0.001);
        assertEquals(0.0, account.getLoan(), 0.001);
    }

    // Test deposit
    @Test
    void testDeposit() {
        account.deposit(200);

        assertEquals(1200.0, account.getBalance(), 0.001);
    }

    // Test withdrawal
    @Test
    void testWithdraw() {
        assertTrue(account.withdraw(300));

        assertEquals(700.0, account.getBalance(), 0.001);
    }

    // Test insufficient funds
    @Test
    void testInsufficientFunds() {
        assertFalse(account.withdraw(1500));

        assertEquals(1000.0, account.getBalance(), 0.001);
    }

    // Test loan approval
    @Test
    void testApproveLoan() {
        account.approveLoan(400);

        assertEquals(400.0, account.getLoan(), 0.001);
    }

    // Test loan repayment
    @Test
    void testRepayLoan() {
        account.approveLoan(400);

        assertTrue(account.repayLoan(200));

        assertEquals(200.0, account.getLoan(), 0.001);
    }

    // Test repayment exceeding loan
    @Test
    void testRepayLoanExceedingAmount() {
        account.approveLoan(400);

        assertFalse(account.repayLoan(500));

        assertEquals(400.0, account.getLoan(), 0.001);
    }
}


	



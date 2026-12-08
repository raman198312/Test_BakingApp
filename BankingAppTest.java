package atu.git.ie;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;



import static org.junit.jupiter.api.Assertions.*;

import java.util.concurrent.TimeUnit;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;
import org.junit.jupiter.api.DisplayName;
import org.junit.platform.suite.api.Suite;
import org.junit.platform.suite.api.SelectClasses;


import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class BankingAppTest {

    private BankingApp bank;

    // Runs once before all tests
    @BeforeAll
    static void beforeAll() {
        System.out.println("Starting BankingApp tests");
    }

    // Runs before every individual test
    @BeforeEach
    void setUp() {
        bank = new BankingApp();

        bank.addAccount("Alice", 1000);
        bank.addAccount("Bob", 500);
    }

    // Runs after every individual test
    @AfterEach
    void tearDown() {
        bank = null;
    }

    // Runs once after all tests
    @AfterAll
    static void afterAll() {
        System.out.println("BankingApp tests completed");
    }

    // ==================================
    // ACCOUNT TESTS
    // ==================================

    @Test
    @DisplayName("Test adding a new account")
    void testAddAccount() {

        bank.addAccount("Charlie", 200);

        assertEquals(200.0, bank.getBalance("Charlie"), 0.001);
    }

    @Test
    @DisplayName("Test account balance for unknown account")
    void testUnknownAccount() {

        assertNull(bank.getBalance("Unknown"));
    }

    // ==================================
    // DEPOSIT TESTS
    // ==================================

    @Test
    @DisplayName("Test successful deposit")
    void testDeposit() {

        assertTrue(bank.deposit("Alice", 200));

        assertEquals(1200.0, bank.getBalance("Alice"), 0.001);
    }

    @ParameterizedTest
    @ValueSource(doubles = {10, 50, 100, 200, 500})
    @DisplayName("Test deposits with different amounts")
    void testParameterizedDeposit(double amount) {

        assertTrue(bank.deposit("Alice", amount));

        assertEquals(1000 + amount,
                bank.getBalance("Alice"), 0.001);
    }

    @Test
    @DisplayName("Test negative deposit")
    void testNegativeDeposit() {

        assertFalse(bank.deposit("Alice", -100));

        assertEquals(1000.0, bank.getBalance("Alice"), 0.001);
    }

    @Test
    @DisplayName("Test deposit to unknown account")
    void testDepositUnknownAccount() {

        assertFalse(bank.deposit("Unknown", 100));
    }

    // ==================================
    // WITHDRAWAL TESTS
    // ==================================

    @Test
    @DisplayName("Test successful withdrawal")
    void testWithdraw() {

        assertTrue(bank.withdraw("Bob", 300));

        assertEquals(200.0, bank.getBalance("Bob"), 0.001);
    }

    @ParameterizedTest
    @ValueSource(doubles = {10, 50, 100, 200})
    @DisplayName("Test withdrawals with different amounts")
    void testParameterizedWithdraw(double amount) {

        assertTrue(bank.withdraw("Alice", amount));

        assertEquals(1000 - amount,
                bank.getBalance("Alice"), 0.001);
    }

    @Test
    @DisplayName("Test insufficient funds")
    void testInsufficientFunds() {

        assertFalse(bank.withdraw("Bob", 1000));

        assertEquals(500.0, bank.getBalance("Bob"), 0.001);
    }

    @Test
    @DisplayName("Test negative withdrawal")
    void testNegativeWithdraw() {

        assertFalse(bank.withdraw("Alice", -100));
    }

    // ==================================
    // LOAN TESTS
    // ==================================

    @Test
    @DisplayName("Test loan approval")
    void testApproveLoan() {

        assertTrue(bank.approveLoan("Alice", 400));

        assertEquals(400.0, bank.getLoan("Alice"), 0.001);
    }

    @Test
    @DisplayName("Test loan exceeding available deposits")
    void testLoanExceedsDeposits() {

        assertFalse(bank.approveLoan("Alice", 2000));

        assertEquals(0.0, bank.getLoan("Alice"), 0.001);
    }

    @Test
    @DisplayName("Test loan repayment")
    void testRepayLoan() {

        bank.approveLoan("Alice", 400);

        assertTrue(bank.repayLoan("Alice", 200));

        assertEquals(200.0, bank.getLoan("Alice"), 0.001);
    }

    @Test
    @DisplayName("Test repayment exceeding loan")
    void testRepaymentExceedsLoan() {

        bank.approveLoan("Alice", 400);

        assertFalse(bank.repayLoan("Alice", 500));

        assertEquals(400.0, bank.getLoan("Alice"), 0.001);
    }

    // ==================================
    // TOTAL DEPOSITS TESTS
    // ==================================

    @Test
    @DisplayName("Test total deposits")
    void testTotalDeposits() {

        assertEquals(1500.0, bank.getTotalDeposits(), 0.001);
    }

    @Test
    @DisplayName("Test total deposits after transactions")
    void testTotalDepositsAfterTransactions() {

        bank.deposit("Alice", 200);
        bank.withdraw("Bob", 100);

        assertEquals(1600.0, bank.getTotalDeposits(), 0.001);
    }

    @Test
    @DisplayName("Test total deposits after loan approval and repayment")
    void testTotalDepositsAfterLoan() {

        bank.approveLoan("Alice", 400);
        bank.repayLoan("Alice", 200);

        assertEquals(1300.0, bank.getTotalDeposits(), 0.001);
    }

    // ==================================
    // EXCEPTION TESTS
    // ==================================

    @Test
    @DisplayName("Test IllegalArgumentException")
    void testInvalidAccountName() {

        assertThrows(IllegalArgumentException.class,
                () -> bank.addAccount(null, 100));
    }

    @Test
    @DisplayName("Test IllegalStateException")
    void testDuplicateAccount() {

        assertThrows(IllegalStateException.class,
                () -> bank.addAccount("Alice", 500));
    }

    @Test
    @DisplayName("Test invalid initial deposit")
    void testInvalidInitialDeposit() {

        assertThrows(IllegalArgumentException.class,
                () -> bank.addAccount("Charlie", -100));
    }

    // ==================================
    // TIMEOUT TEST
    // ==================================

    @Test
    @Timeout(value = 2, unit = TimeUnit.SECONDS)
    @DisplayName("Test banking operations execute within two seconds")
    void testTimeout() {

        bank.deposit("Alice", 100);
        bank.withdraw("Bob", 100);
        bank.approveLoan("Alice", 200);
        bank.repayLoan("Alice", 100);

        assertEquals(1100.0, bank.getBalance("Alice"), 0.001);
    }



	
	}



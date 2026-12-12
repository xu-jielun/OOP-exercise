package test;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import exception.*;
import model.*;
import service.*;

class ServiceTest {
    private Bank bank;
    private CustomerService customers;
    private AccountService accounts;
    private TransactionService transactions;
    private EmployeeService employees;
    private ReportService reports;

    @BeforeEach
    void setUp() throws BankException {
        bank = Bank.getInstance();
        bank.clear();
        customers = new CustomerService(bank);
        accounts = new AccountService(bank);
        transactions = new TransactionService(bank);
        employees = new EmployeeService(bank);
        reports = new ReportService(bank);
        customers.add(1, "Nguyen Van A", "0123456789", "0900000001", CustomerType.STANDARD);
        customers.add(2, "Tran Thi B", "9876543210", "0900000002", CustomerType.VIP);
    }

    private Transaction sample(){
        return new Transaction("T", TransactionType.WITHDRAW, 1000, LocalDateTime.now(), TransactionStatus.SUCCESS, null, null, "");
    }

    @Test
    void checkingFeeIsFlatForStandardAndFreeForVip() throws BankException {
        int a = accounts.open(AccountType.CHECKING, 1, 0, 0);
        int b = accounts.open(AccountType.CHECKING, 2, 0, 0);
        assertEquals(1100, accounts.searchAccount(a).getFeePolicy().calculateFee(sample()), 0.001);
        assertEquals(0, accounts.searchAccount(b).getFeePolicy().calculateFee(sample()), 0.001);
    }

    @Test
    void transferChargesFeeToSenderAndUpdatesBalances() throws BankException {
        int a = accounts.open(AccountType.CHECKING, 1, 1_000_000, 0);
        int b = accounts.open(AccountType.CHECKING, 2, 0, 0);
        transactions.transfer(a, b, 100_000, "test");
        assertEquals(898_900, accounts.searchAccount(a).getBalance(), 0.001);
        assertEquals(100_000, accounts.searchAccount(b).getBalance(), 0.001);
    }

    @Test
    void unknownAccountThrowsNotFound(){
        assertThrows(AccountNotFoundException.class, () -> transactions.deposit(999999, 1));
    }

    @Test
    void maxTwoAccountsPerType() throws BankException {
        accounts.open(AccountType.CHECKING, 1, 0, 0);
        accounts.open(AccountType.CHECKING, 1, 0, 0);
        assertThrows(BankException.class, () -> accounts.open(AccountType.CHECKING, 1, 0, 0));
    }

    @Test
    void maxFiveAccountsPerCustomer() throws BankException {
        accounts.open(AccountType.CHECKING, 1, 0, 0);
        accounts.open(AccountType.CHECKING, 1, 0, 0);
        accounts.open(AccountType.SAVING, 1, 0, 0.06, 6, 0);
        accounts.open(AccountType.SAVING, 1, 0, 0.06, 6, 0);
        accounts.open(AccountType.CREDIT, 1, 0, 1000, 0);
        assertThrows(BankException.class, () -> accounts.open(AccountType.LOAN, 1, 0, 1000, 0.1, 12));
    }

    @Test
    void customerTierUpgradesAfterLargeDeposit() throws BankException {
        int a = accounts.open(AccountType.CHECKING, 1, 0, 0);
        transactions.deposit(a, 150_000_000);
        Customer c = bank.getCustomers().findById("1");
        assertEquals(CustomerType.SILVER, c.getCustomerType());
    }

    @Test
    void bankIsSingleton(){
        assertSame(Bank.getInstance(), Bank.getInstance());
    }

    @Test
    void payrollByRoleSumsEachRole() throws BankException {
        employees.addTeller(10, "T1", 1000, LocalDate.now(), 1, 100);
        employees.addTeller(11, "T2", 1000, LocalDate.now(), 2, 100);
        employees.addManager(12, "M1", 5000, LocalDate.now(), 0, 500, 500);
        Map<String, Double> totals = employees.payrollByRole();
        assertEquals(2, totals.size());
        assertEquals(2300, totals.get("Teller"), 0.001);
        assertEquals(6000, totals.get("Manager"), 0.001);
        assertEquals(3, employees.payrollLines().size());
    }

    @Test
    void customerSearchByNameNationalIdAndPhone(){
        assertEquals(1, customers.search("van a").size());
        assertEquals(1, customers.search("9876543210").size());
        assertEquals(1, customers.search("0900000001").size());
        assertTrue(customers.search("khong ton tai").isEmpty());
    }

    @Test
    void monthEndPostsInterestOnAllAccounts() throws BankException {
        accounts.open(AccountType.SAVING, 1, 12_000_000, 0.06, 12, 0);
        accounts.open(AccountType.CHECKING, 2, 1_000_000, 0);
        assertEquals(60_000, accounts.runMonthEnd(), 0.001);
    }

    @Test
    void notifierReceivesMessageAfterTransaction() throws BankException {
        List<String> received = new ArrayList<>();
        bank.addNotifier((c, message) -> received.add(message));
        int a = accounts.open(AccountType.CHECKING, 1, 0, 0);
        transactions.deposit(a, 1000);
        assertEquals(1, received.size());
    }

    @Test
    void abnormalTransactionsAreOverOneHundredMillion() throws BankException {
        int a = accounts.open(AccountType.CHECKING, 2, 0, 0);
        transactions.deposit(a, 200_000_000);
        transactions.deposit(a, 1_000);
        assertEquals(1, reports.abnormalTransactions().size());
    }

    @Test
    void cannotCloseAccountWithBalanceButCanCloseEmptyOne() throws BankException {
        int full = accounts.open(AccountType.CHECKING, 1, 500, 0);
        int empty = accounts.open(AccountType.CHECKING, 1, 0, 0);
        assertThrows(BankException.class, () -> accounts.close(full));
        accounts.close(empty);
        assertEquals(AccountStatus.CLOSED, accounts.searchAccount(empty).getStatus());
    }

    @Test
    void topCustomersAreSortedByTotalBalance() throws BankException {
        int a = accounts.open(AccountType.CHECKING, 1, 1_000, 0);
        int b = accounts.open(AccountType.CHECKING, 2, 9_000, 0);
        List<Customer> top = reports.topCustomers();
        assertEquals("Tran Thi B", top.get(0).getFullName());
        assertEquals(2, top.size());
    }
}

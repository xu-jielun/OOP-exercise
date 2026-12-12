package test;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import org.junit.jupiter.api.Test;
import exception.*;
import model.*;

class AccountTest {
    private Customer customer(){
        return new Customer(1, "Nguyen Van A", CustomerType.STANDARD);
    }

    private long count(Account a, TransactionType type){
        return a.getTransactions().stream().filter(t -> t.getType() == type).count();
    }

    @Test
    void depositIncreasesBalanceAndRecordsHistory() throws BankException {
        CheckingAccount a = new CheckingAccount(customer(), 1000, 0);
        a.deposit(500);
        assertEquals(1500, a.getBalance(), 0.001);
        assertEquals(1, count(a, TransactionType.DEPOSIT));
    }

    @Test
    void depositNonPositiveThrowsInvalidAmount(){
        CheckingAccount a = new CheckingAccount(customer(), 1000, 0);
        assertThrows(InvalidAmountException.class, () -> a.deposit(0));
        assertThrows(InvalidAmountException.class, () -> a.deposit(-5));
        assertEquals(1000, a.getBalance(), 0.001);
    }

    @Test
    void depositToFrozenAccountThrows(){
        CheckingAccount a = new CheckingAccount(customer(), 1000, 0);
        a.setStatus(AccountStatus.FROZEN);
        assertThrows(AccountFrozenException.class, () -> a.deposit(100));
    }

    @Test
    void checkingCanOverdraftWithinLimit() throws BankException {
        CheckingAccount a = new CheckingAccount(customer(), 1000, 500);
        a.withdraw(1400);
        assertEquals(-400, a.getBalance(), 0.001);
    }

    @Test
    void checkingBeyondOverdraftThrowsAndKeepsBalance(){
        CheckingAccount a = new CheckingAccount(customer(), 1000, 500);
        assertThrows(InsufficientFundsException.class, () -> a.withdraw(1600));
        assertEquals(1000, a.getBalance(), 0.001);
    }

    @Test
    void creditWithdrawIncreasesDebt() throws BankException {
        CreditAccount a = new CreditAccount(customer(), 0, 10000, 0);
        a.withdraw(3000);
        assertEquals(3000, a.getCurrentDebt(), 0.001);
    }

    @Test
    void creditWithdrawOverLimitThrows(){
        CreditAccount a = new CreditAccount(customer(), 0, 10000, 0);
        assertThrows(InsufficientFundsException.class, () -> a.withdraw(11000));
        assertEquals(0, a.getCurrentDebt(), 0.001);
    }

    @Test
    void savingEarlyWithdrawCharges1PercentPenalty() throws BankException {
        SavingAccount a = new SavingAccount(customer(), 10_000_000, 0.06, 6, 100_000);
        a.withdraw(1_000_000);
        assertEquals(8_990_000, a.getBalance(), 0.001);
        assertEquals(1, count(a, TransactionType.FEE));
    }

    @Test
    void savingCannotGoBelowMinBalance(){
        SavingAccount a = new SavingAccount(customer(), 10_000_000, 0.06, 6, 100_000);
        assertThrows(InsufficientFundsException.class, () -> a.withdraw(9_950_000));
        assertEquals(10_000_000, a.getBalance(), 0.001);
    }

    @Test
    void transferMovesMoneyAndRecordsBothSides() throws BankException {
        CheckingAccount a = new CheckingAccount(customer(), 1_000_000, 0);
        CheckingAccount b = new CheckingAccount(customer(), 0, 0);
        a.transfer(b, 300_000, "note");
        assertEquals(700_000, a.getBalance(), 0.001);
        assertEquals(300_000, b.getBalance(), 0.001);
        assertEquals(TransactionType.TRANSFER_OUT, a.getTransactions().get(0).getType());
        assertEquals(TransactionType.TRANSFER_IN, b.getTransactions().get(0).getType());
    }

    @Test
    void transferToFrozenAccountIsAtomic(){
        CheckingAccount a = new CheckingAccount(customer(), 1_000_000, 0);
        CheckingAccount b = new CheckingAccount(customer(), 0, 0);
        b.setStatus(AccountStatus.FROZEN);
        assertThrows(AccountFrozenException.class, () -> a.transfer(b, 300_000));
        assertEquals(1_000_000, a.getBalance(), 0.001);
        assertEquals(0, b.getBalance(), 0.001);
        assertTrue(a.getTransactions().isEmpty());
    }

    @Test
    void transferOverDailyLimitThrows() throws BankException {
        CheckingAccount a = new CheckingAccount(customer(), 2_000_000_000.0, 0);
        CheckingAccount b = new CheckingAccount(customer(), 0, 0);
        a.transfer(b, 400_000_000);
        assertThrows(DailyLimitExceededException.class, () -> a.transfer(b, 200_000_000));
        assertEquals(400_000_000, b.getBalance(), 0.001);
    }

    @Test
    void transferToSelfOrNullThrows(){
        CheckingAccount a = new CheckingAccount(customer(), 1000, 0);
        assertThrows(BankException.class, () -> a.transfer(a, 100));
        assertThrows(AccountNotFoundException.class, () -> a.transfer(null, 100));
    }

    @Test
    void statementFiltersByDateRange() throws BankException {
        CheckingAccount a = new CheckingAccount(customer(), 0, 0);
        a.deposit(100);
        LocalDate today = LocalDate.now();
        assertEquals(1, a.getStatement(today, today).size());
        assertEquals(0, a.getStatement(today.minusDays(5), today.minusDays(1)).size());
    }

    @Test
    void monthlyInterestDiffersByAccountType(){
        SavingAccount s = new SavingAccount(customer(), 12_000_000, 0.06, 12, 0);
        CreditAccount c = new CreditAccount(customer(), 0, 10_000_000, 1_200_000);
        CheckingAccount k = new CheckingAccount(customer(), 5_000_000, 0);
        assertEquals(60_000, s.calculateMonthlyInterest(), 0.001);
        assertEquals(18_000, c.calculateMonthlyInterest(), 0.001);
        assertEquals(0, k.calculateMonthlyInterest(), 0.001);
    }

    @Test
    void applyInterestToSavingIncreasesBalanceAndRecordsInterest(){
        SavingAccount s = new SavingAccount(customer(), 12_000_000, 0.06, 12, 0);
        double posted = s.applyMonthlyInterest();
        assertEquals(60_000, posted, 0.001);
        assertEquals(12_060_000, s.getBalance(), 0.001);
        assertEquals(1, count(s, TransactionType.INTEREST));
    }

    @Test
    void applyInterestToCreditIncreasesDebt(){
        CreditAccount c = new CreditAccount(customer(), 0, 10_000_000, 1_200_000);
        c.applyMonthlyInterest();
        assertEquals(1_218_000, c.getCurrentDebt(), 0.001);
        assertEquals(1, count(c, TransactionType.INTEREST));
    }

    @Test
    void frozenAccountEarnsNoInterest(){
        SavingAccount s = new SavingAccount(customer(), 12_000_000, 0.06, 12, 0);
        s.setStatus(AccountStatus.FROZEN);
        assertEquals(0, s.applyMonthlyInterest(), 0.001);
        assertEquals(12_000_000, s.getBalance(), 0.001);
    }

    @Test
    void cannotCloseAccountWithBalanceOrDebt(){
        CheckingAccount a = new CheckingAccount(customer(), 100, 0);
        CheckingAccount empty = new CheckingAccount(customer(), 0, 0);
        CreditAccount indebted = new CreditAccount(customer(), 0, 1000, 500);
        assertFalse(a.canClose());
        assertTrue(empty.canClose());
        assertFalse(indebted.canClose());
    }

    @Test
    void loanDoesNotSupportWithdraw(){
        LoanAccount l = new LoanAccount(customer(), 0, 1_000_000, 0.12, 12);
        assertThrows(UnsupportedOperationException.class, () -> l.withdraw(1));
    }

    @Test
    void negativeInitialBalanceIsRejected(){
        assertThrows(IllegalArgumentException.class, () -> new CheckingAccount(customer(), -1, 0));
    }
}

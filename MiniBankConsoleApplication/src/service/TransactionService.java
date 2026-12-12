package service;

import java.time.LocalDate;
import java.util.List;
import exception.AccountNotFoundException;
import exception.BankException;
import model.Account;
import model.Customer;
import model.Transaction;
import util.MoneyFormat;

public class TransactionService {
    private final Bank bank;

    public TransactionService(Bank bank){
        this.bank = bank;
    }

    public void deposit(int accountNumber, double amount) throws BankException {
        Account acc = find(accountNumber);
        acc.deposit(amount);
        settle(acc, "Nap " + MoneyFormat.format(amount) + " vao tai khoan " + accountNumber);
    }

    public void withdraw(int accountNumber, double amount) throws BankException {
        Account acc = find(accountNumber);
        try {
            acc.withdraw(amount);
        } catch (UnsupportedOperationException e) {
            throw new BankException(e.getMessage());
        }
        settle(acc, "Rut " + MoneyFormat.format(amount) + " tu tai khoan " + accountNumber);
    }

    public void transfer(int fromNumber, int toNumber, double amount, String note) throws BankException {
        Account from = find(fromNumber);
        Account to = find(toNumber);
        try {
            from.transfer(to, amount, note);
        } catch (UnsupportedOperationException e) {
            throw new BankException(e.getMessage());
        }
        settle(from, "Chuyen " + MoneyFormat.format(amount) + " tu " + fromNumber + " den " + toNumber);
        refreshTier(to.getOwner());
        bank.broadcast(to.getOwner(), "Nhan " + MoneyFormat.format(amount) + " vao tai khoan " + toNumber + " tu " + fromNumber);
    }

    public List<Transaction> statement(int accountNumber, LocalDate from, LocalDate to) throws BankException {
        return find(accountNumber).getStatement(from, to);
    }

    private Account find(int accountNumber) throws AccountNotFoundException {
        Account acc = bank.getAccounts().findById(String.valueOf(accountNumber));
        if (acc == null) {
            throw new AccountNotFoundException("Khong tim thay tai khoan " + accountNumber);
        }
        return acc;
    }

    private void settle(Account acc, String message) throws BankException {
        List<Transaction> history = acc.getTransactions();
        Transaction last = history.get(history.size() - 1);
        double fee = acc.getFeePolicy().calculateFee(last);
        if (fee > 0) {
            acc.chargeFee(fee);
        }
        refreshTier(acc.getOwner());
        bank.broadcast(acc.getOwner(), message);
    }

    private void refreshTier(Customer owner){
        owner.setCustomerType(CustomerService.tierFor(owner.getTotalBalance()));
    }
}

package service;

import java.util.ArrayList;
import java.util.List;
import exception.AccountNotFoundException;
import exception.BankException;
import model.Account;
import model.AccountStatus;
import model.AccountType;
import model.Customer;

public class AccountService {
    public static final int MAX_ACCOUNTS_PER_CUSTOMER = 5;
    public static final int MAX_ACCOUNTS_PER_TYPE = 2;

    private final Bank bank;

    public AccountService(Bank bank){
        this.bank = bank;
    }

    public int open(AccountType type, int customerId, double... params) throws BankException {
        Customer c = bank.getCustomers().findById(String.valueOf(customerId));
        if (c == null) {
            throw new BankException("Khong tim thay khach hang");
        }
        Account acc = AccountFactory.createAccount(type, c, params);
        if (c.getAccounts().size() >= MAX_ACCOUNTS_PER_CUSTOMER) {
            throw new BankException("Moi khach hang toi da " + MAX_ACCOUNTS_PER_CUSTOMER + " tai khoan");
        }
        long sameType = c.getAccounts().stream().filter(a -> a.getClass() == acc.getClass()).count();
        if (sameType >= MAX_ACCOUNTS_PER_TYPE) {
            throw new BankException("Moi loai tai khoan toi da " + MAX_ACCOUNTS_PER_TYPE + " tai khoan");
        }
        c.openAccount(acc);
        bank.getAccounts().add(acc);
        return acc.getAccountNumber();
    }

    public void close(int accountNumber) throws BankException {
        Account acc = searchAccount(accountNumber);
        if (!acc.canClose()) {
            throw new BankException("Khong the dong tai khoan con so du hoac con du no");
        }
        acc.setStatus(AccountStatus.CLOSED);
        acc.getOwner().closeAccount(acc);
    }

    public void freeze(int accountNumber) throws BankException {
        Account acc = searchAccount(accountNumber);
        if (acc.getStatus() == AccountStatus.CLOSED) {
            throw new BankException("Tai khoan da dong");
        }
        acc.setStatus(AccountStatus.FROZEN);
    }

    public void unfreeze(int accountNumber) throws BankException {
        Account acc = searchAccount(accountNumber);
        if (acc.getStatus() == AccountStatus.CLOSED) {
            throw new BankException("Tai khoan da dong");
        }
        acc.setStatus(AccountStatus.ACTIVE);
    }

    public Account searchAccount(int accountNumber) throws AccountNotFoundException {
        Account acc = bank.getAccounts().findById(String.valueOf(accountNumber));
        if (acc == null) {
            throw new AccountNotFoundException("Khong tim thay tai khoan " + accountNumber);
        }
        return acc;
    }

    public List<Account> searchAccount(String ownerName){
        List<Account> result = new ArrayList<>();
        if (ownerName == null || ownerName.isBlank()) {
            return result;
        }
        String key = ownerName.trim().toLowerCase();
        for (Account a : bank.getAccounts().findAll()) {
            if (a.getOwner() != null && a.getOwner().getFullName().toLowerCase().contains(key)) {
                result.add(a);
            }
        }
        return result;
    }

    public double runMonthEnd(){
        double total = 0;
        for (Account a : bank.getAccounts().findAll()) {
            total += a.applyMonthlyInterest();
        }
        return total;
    }
}

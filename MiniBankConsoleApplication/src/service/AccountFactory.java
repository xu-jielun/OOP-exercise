package service;

import exception.BankException;
import model.Account;
import model.AccountType;
import model.CheckingAccount;
import model.CreditAccount;
import model.Customer;
import model.LoanAccount;
import model.SavingAccount;

public final class AccountFactory {
    private AccountFactory(){
    }

    public static Account createAccount(AccountType type, Customer customer, double... p) throws BankException {
        if (customer == null) {
            throw new BankException("Thieu thong tin khach hang");
        }
        if (type == null) {
            throw new BankException("Thieu loai tai khoan");
        }
        if (p.length != type.getPrompts().length) {
            throw new BankException("Sai so luong tham so cho tai khoan " + type);
        }
        try {
            switch (type) {
                case SAVING:
                    return new SavingAccount(customer, p[0], p[1], (int) p[2], p[3]);
                case CHECKING:
                    return new CheckingAccount(customer, p[0], p[1]);
                case CREDIT:
                    return new CreditAccount(customer, p[0], p[1], p[2]);
                case LOAN:
                    return new LoanAccount(customer, p[0], p[1], p[2], (int) p[3]);
                default:
                    throw new BankException("Loai tai khoan khong ho tro");
            }
        } catch (IllegalArgumentException e) {
            throw new BankException(e.getMessage());
        }
    }
}

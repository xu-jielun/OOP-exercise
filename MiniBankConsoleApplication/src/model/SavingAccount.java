package model;

import java.time.LocalDate;
import exception.*;

public class SavingAccount extends Account {

    private double interestRate;
    private int termInMonths;
    private double minBalance;
    private LocalDate maturityDate;

    public SavingAccount(
            Customer owner,
            double balance,
            double interestRate,
            int termInMonths,
            double minBalance
    ) {
        super(
                owner,
                balance,
                AccountStatus.ACTIVE,
                LocalDate.now()
        );

        this.interestRate = interestRate;
        this.termInMonths = termInMonths;
        this.maturityDate = getOpenDate().plusMonths(termInMonths);
        this.minBalance = minBalance;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public int getTermInMonths() {
        return termInMonths;
    }

    public double getMinBalance() {
        return minBalance;
    }

    @Override
    public void withdraw(double amount, TransactionType type, String note) throws BankException {
        if (amount <= 0) {
            throw new InvalidAmountException(
                    "So tien rut phai lon hon 0"
            );
        }

        if(getStatus() == AccountStatus.FROZEN || getStatus()== AccountStatus.CLOSED){
            throw new AccountFrozenException("Tai khoan khong duoc phep giao dich");
        }

        boolean early = LocalDate.now().isBefore(maturityDate);
        double penalty = early ? amount * 0.01 : 0;

        if (amount + penalty > getBalance() - minBalance) {
            throw new InsufficientFundsException(
                    "Khong the rut qua so du toi thieu"
            );
        }

        decreaseBalance(amount + penalty);
        recordTransaction(type, amount, String.valueOf(getAccountNumber()), null, note);

        if(penalty > 0){
            recordTransaction(TransactionType.FEE, penalty, String.valueOf(getAccountNumber()), null, "Phat rut truoc han");
        }
    }

    @Override
    public double calculateMonthlyInterest() {
        return getBalance() * interestRate / 12;
    }
}
package model;

import java.time.LocalDate;

public class SavingAccount extends Account {

    private double interestRate;
    private int termInMonths;
    private double minBalance;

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
    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException(
                    "So tien rut phai lon hon 0"
            );
        }

        if (amount > getBalance() - minBalance) {
            throw new IllegalArgumentException(
                    "Khong the rut qua so du toi thieu"
            );
        }

        decreaseBalance(amount);
    }

    @Override
    public double calculateMonthlyInterest() {
        return getBalance() * interestRate / 12;
    }
}
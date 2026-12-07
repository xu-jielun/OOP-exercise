package model;

import java.time.LocalDate;

public class CreditAccount extends Account {
    private double creditLimit;
    private double currentDebt;

    public CreditAccount(Customer owner, double balance, AccountStatus status, LocalDate openDate, double creditLimit, double currentDebt){
        super(owner, balance, AccountStatus.ACTIVE, LocalDate.now());
        this.creditLimit = creditLimit;
        this.currentDebt = currentDebt;
    }

    public double getCreditLimit(){
        return creditLimit;
    }

    public void setCreditLimit(double creditLimit){
        this.creditLimit = creditLimit;
    }

    public double getCurrentDebt(){
        return currentDebt;
    }

    public void setCurrentDebt(double currentDebt){
        this.currentDebt = currentDebt;
    }

    @Override 
    public void withdraw(double amount){
        if(amount <= 0){
            throw new IllegalArgumentException("So tien rut phai lon hon 0");
        }

        if (getStatus() == AccountStatus.FROZEN || getStatus() == AccountStatus.CLOSED){
            throw new IllegalArgumentException("Tai khoan khong duoc phep giao dich");
        }

        if(currentDebt + amount  > creditLimit){
            throw new IllegalArgumentException("Vuot qua han muc tin dung");
        }

        currentDebt += amount;
    }

    @Override 
    public double calculateMonthlyInterest(){
        return currentDebt * 0.18 / 12;
    }
}

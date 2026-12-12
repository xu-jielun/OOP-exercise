package model;

import java.time.LocalDate;
import exception.*;

public class CreditAccount extends Account {
    private double creditLimit;
    private double currentDebt;

    public CreditAccount(Customer owner, double balance, double creditLimit, double currentDebt){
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
    public void withdraw(double amount, TransactionType type, String note) throws BankException{
        if(amount <= 0){
            throw new InvalidAmountException("So tien rut phai lon hon 0");
        }

        if (getStatus() == AccountStatus.FROZEN || getStatus() == AccountStatus.CLOSED){
            throw new AccountFrozenException("Tai khoan khong duoc phep giao dich");
        }

        if(currentDebt + amount  > creditLimit){
            throw new InsufficientFundsException("Vuot qua han muc tin dung");
        }

        currentDebt += amount;

        recordTransaction(type, amount, String.valueOf(getAccountNumber()), null, note);
    }

    @Override 
    public double calculateMonthlyInterest(){
        return currentDebt * 0.18 / 12;
    }

    @Override
    protected boolean postInterest(double interest){
        currentDebt += interest;
        recordTransaction(TransactionType.INTEREST, interest, String.valueOf(getAccountNumber()), null, "Lai tin dung");
        return true;
    }

    @Override
    public boolean canClose(){
        return super.canClose() && currentDebt == 0;
    }
}

package model;

import java.time.LocalDate;
import exception.*;
import service.FlatFeePolicy;
import service.IFeePolicy;
import service.VipFreeFeePolicy;

public class CheckingAccount extends Account {
    private static final double TRANSACTION_FEE = 1100;
    private double overdraftLimit;

    public CheckingAccount(Customer owner, double balance, double overdraftLimit){
        super(owner, balance, AccountStatus.ACTIVE, LocalDate.now());
        this.overdraftLimit = overdraftLimit;
    }

    public double getOverdraftLimit(){
        return overdraftLimit;
    }

    public void setOverdraftLimit(double overdraftLimit){
        this.overdraftLimit = overdraftLimit;
    }

    @Override 
    public void withdraw(double amount, TransactionType type, String note) throws BankException {
        if(amount <= 0){
            throw new InvalidAmountException("So tien rut phai lon hon 0");
        }

        if (getStatus() == AccountStatus.FROZEN || getStatus() == AccountStatus.CLOSED){
            throw new AccountFrozenException("Tai khoan khong duoc phep giao dich");
        }

        if (amount>getBalance() + overdraftLimit){
            throw new InsufficientFundsException("Vuot qua han muc thau chi");
        }

        decreaseBalance(amount);

        recordTransaction(type, amount, String.valueOf(getAccountNumber()), null, note);
    }

    @Override 
    public double calculateMonthlyInterest(){
        return 0;
    }

    @Override
    public IFeePolicy getFeePolicy(){
        if (getOwner() != null && getOwner().getCustomerType() == CustomerType.VIP) {
            return new VipFreeFeePolicy();
        }
        return new FlatFeePolicy(TRANSACTION_FEE);
    }
}

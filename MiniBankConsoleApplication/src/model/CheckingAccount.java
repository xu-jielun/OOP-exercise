package model;

import java.time.LocalDate;

public class CheckingAccount extends Account {
    private double overdraftLimit;

    public CheckingAccount(Customer owner, double balance, AccountStatus status, LocalDate openDate, double overdraftLimit){
        super(owner, balance, AccountStatus.ACTIVE, LocalDate.now());
    }

    public double getOverdraftLimit(){
        return overdraftLimit;
    }

    public void setOverdraftLimit(double overdraftLimit){
        this.overdraftLimit = overdraftLimit;
    }

    @Override 
    public void withdraw(double amount){
        if(amount <= 0){
            throw new IllegalArgumentException("So tien rut phai lon hon 0");
        }

        if (getStatus() == AccountStatus.FROZEN || getStatus() == AccountStatus.CLOSED){
            throw new IllegalArgumentException("Tai khoan khong duoc phep giao dich");
        }

        if (amount>getBalance() + overdraftLimit){
            throw new IllegalArgumentException("Vuot qua han muc thau chi");
        }

        decreaseBalance(amount);
    }

    @Override 
    public double calculateMonthlyInterest(){
        return 0;
    }
}

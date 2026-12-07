package model;

import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;

public abstract class Account implements IInterestBearing, IReportable{
    private static int nextAccountNumber = 100001;
    private double balance;
    private Customer owner;
    private AccountStatus status;
    private final int accountNumber;
    private LocalDate openDate;
    private List<Transaction> transactions = new ArrayList<>();

    public Account(){
        status = AccountStatus.ACTIVE;
        openDate = LocalDate.now();
        accountNumber = nextAccountNumber++;
    }

    public Account(Customer owner, double balance, AccountStatus status, LocalDate openDate){
        if(balance < 0){
            throw new IllegalArgumentException(
                "So du khong duoc am"
            );
        }
        
        this.balance = balance;
        this.owner = owner;
        this.status = status;
        this.accountNumber = Account.nextAccountNumber++;
        this.openDate = openDate;
    }
    
    public double getBalance(){
        return balance;
    }

    public Customer getOwner(){
        return owner;
    }

    public void setOwner(Customer owner){
        this.owner = owner;
    }

    public AccountStatus getStatus(){
        return status;
    }

    public void setStatus(AccountStatus status){
        this.status=status;
    }

    public LocalDate getOpenDate(){
        return openDate;
    }

    public void setOpenDate(LocalDate openDate){
        this.openDate = openDate;
    }

    public int getAccountNumber(){
        return accountNumber;
    }

    public final void deposit(double amount){
        if(amount <= 0){
            throw new IllegalArgumentException(
                "So tien nap phai lon hon 0"
            );
        }
        if(status == AccountStatus.FROZEN || status==AccountStatus.CLOSED){
            throw new IllegalStateException(
                "Tai khoan khong duoc phep giao dich"
            );
        }

        balance += amount;

    }

    public abstract void withdraw(double amount);

    public void transfer(Account to, double amount){
        transfer(to, amount, "");
    }

    public void transfer(Account to, double amount, String note){
        
    }

    public abstract double calculateMonthlyInterest();

    public List<Transaction> getStatement(
        LocalDate from,
        LocalDate to
    ) {
        return new ArrayList<>();
    }

    protected void decreaseBalance(double amount){
        balance -= amount;
    }
}

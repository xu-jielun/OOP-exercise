package model;

import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;
import exception.*;
import java.time.LocalDateTime;

public abstract class Account implements IInterestBearing, IReportable{
    private static int nextAccountNumber = 100001;
    private double balance;
    private Customer owner;
    private AccountStatus status;
    private final int accountNumber;
    private LocalDate openDate;
    private List<Transaction> transactions = new ArrayList<>();
    private static int nextTransactionNumber = 1;

    protected void recordTransaction(TransactionType type, double amount, String from, String to, String note){
        Transaction t = new Transaction("TX" + nextTransactionNumber++, type, amount, LocalDateTime.now(), TransactionStatus.SUCCESS, from, to, note);
        transactions.add(t);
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

    public final void deposit(double amount) throws BankException{
        deposit(amount, TransactionType.DEPOSIT, "Nap tien");
    }

    public final void deposit(double amount, TransactionType type, String note) throws BankException{
        if(amount <= 0){
            throw new InvalidAmountException(
                "So tien nap phai lon hon 0"
            );
        }
        if(status == AccountStatus.FROZEN || status==AccountStatus.CLOSED){
            throw new AccountFrozenException(
                "Tai khoan khong duoc phep giao dich"
            );
        }

        balance += amount;

        recordTransaction(type, amount, null, String.valueOf(accountNumber), note);
    }

    public void withdraw(double amount)throws BankException{
        withdraw(amount, TransactionType.WITHDRAW, "Rut tien");
    }

    public abstract void withdraw(double amount, TransactionType type, String note) throws BankException;

    public void transfer(Account to, double amount) throws BankException{
        transfer(to, amount, "");
    }

    public void transfer(Account to, double amount, String note) throws BankException{
        if (to == null) {
        throw new AccountNotFoundException("Khong tim thay tai khoan nhan");
    }
    if (to == this) {
        throw new BankException("Khong the chuyen cho chinh minh");
    }
    if (amount <= 0) {
        throw new InvalidAmountException("So tien chuyen phai lon hon 0");
    }
    if (to.getStatus() == AccountStatus.FROZEN || to.getStatus() == AccountStatus.CLOSED) {
        throw new AccountFrozenException("Tai khoan nhan khong duoc phep giao dich");
    }

    withdraw(amount, TransactionType.TRANSFER_OUT, note);
    to.deposit(amount, TransactionType.TRANSFER_IN, note);
    }

    public abstract double calculateMonthlyInterest();

    public List<Transaction> getStatement(
        LocalDate from,
        LocalDate to
    ) {
        List<Transaction> result = new ArrayList<>();
        for(Transaction t : transactions){
            LocalDate date = t.getTimestamp().toLocalDate();
            if(!date.isBefore(from) && !date.isAfter(to)){
                result.add(t);
            }
        }
        return result;
    }

    protected void decreaseBalance(double amount){
        balance -= amount;
    }

    @Override
    public String generateReport(){
        return "Account[" + accountNumber + "," + owner.getFullName() + ","  + balance + "," + status + "]";
    }
}

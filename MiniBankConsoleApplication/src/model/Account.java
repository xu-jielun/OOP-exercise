package model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import exception.*;
import service.FlatFeePolicy;
import service.IFeePolicy;

public abstract class Account implements IInterestBearing, IReportable {
    public static final double DAILY_TRANSFER_LIMIT = 500_000_000;
    private static int nextAccountNumber = 100001;
    private static int nextTransactionNumber = 1;

    private double balance;
    private Customer owner;
    private AccountStatus status;
    private final int accountNumber;
    private LocalDate openDate;
    private final List<Transaction> transactions = new ArrayList<>();

    public Account(Customer owner, double balance, AccountStatus status, LocalDate openDate){
        if(balance < 0){
            throw new IllegalArgumentException("So du khong duoc am");
        }
        this.balance = balance;
        this.owner = owner;
        this.status = status;
        this.accountNumber = Account.nextAccountNumber++;
        this.openDate = openDate;
    }

    protected void recordTransaction(TransactionType type, double amount, String from, String to, String note){
        Transaction t = new Transaction("TX" + nextTransactionNumber++, type, amount, LocalDateTime.now(), TransactionStatus.SUCCESS, from, to, note);
        transactions.add(t);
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

    public List<Transaction> getTransactions(){
        return Collections.unmodifiableList(transactions);
    }

    public final void deposit(double amount) throws BankException{
        deposit(amount, TransactionType.DEPOSIT, "Nap tien");
    }

    public final void deposit(double amount, TransactionType type, String note) throws BankException{
        if(amount <= 0){
            throw new InvalidAmountException("So tien nap phai lon hon 0");
        }
        if(status == AccountStatus.FROZEN || status == AccountStatus.CLOSED){
            throw new AccountFrozenException("Tai khoan khong duoc phep giao dich");
        }
        balance += amount;
        recordTransaction(type, amount, null, String.valueOf(accountNumber), note);
    }

    public void withdraw(double amount) throws BankException{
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
        if (transferredToday() + amount > DAILY_TRANSFER_LIMIT) {
            throw new DailyLimitExceededException("Vuot han muc chuyen khoan trong ngay");
        }
        withdraw(amount, TransactionType.TRANSFER_OUT, note);
        to.deposit(amount, TransactionType.TRANSFER_IN, note);
    }

    private double transferredToday(){
        LocalDate today = LocalDate.now();
        double sum = 0;
        for (Transaction t : transactions) {
            if (t.getType() == TransactionType.TRANSFER_OUT
                    && t.getStatus() == TransactionStatus.SUCCESS
                    && t.getTimestamp().toLocalDate().equals(today)) {
                sum += t.getAmount();
            }
        }
        return sum;
    }

    public abstract double calculateMonthlyInterest();

    public final double applyMonthlyInterest(){
        if (status != AccountStatus.ACTIVE) {
            return 0;
        }
        double interest = calculateMonthlyInterest();
        if (interest <= 0) {
            return 0;
        }
        return postInterest(interest) ? interest : 0;
    }

    protected boolean postInterest(double interest){
        increaseBalance(interest);
        recordTransaction(TransactionType.INTEREST, interest, null, String.valueOf(accountNumber), "Lai thang");
        return true;
    }

    public final void chargeFee(double fee) throws BankException{
        if (fee <= 0) {
            throw new InvalidAmountException("Phi phai lon hon 0");
        }
        decreaseBalance(fee);
        recordTransaction(TransactionType.FEE, fee, String.valueOf(accountNumber), null, "Phi giao dich");
    }

    public IFeePolicy getFeePolicy(){
        return new FlatFeePolicy(0);
    }

    public boolean canClose(){
        return Math.abs(balance) < 0.0001;
    }

    public List<Transaction> getStatement(LocalDate from, LocalDate to){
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

    protected void increaseBalance(double amount){
        balance += amount;
    }

    @Override
    public String generateReport(){
        String ownerName = owner == null ? "N/A" : owner.getFullName();
        return getClass().getSimpleName() + "[" + accountNumber + "," + ownerName + "," + balance + "," + status + "]";
    }
}

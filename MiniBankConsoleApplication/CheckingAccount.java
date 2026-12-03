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
}

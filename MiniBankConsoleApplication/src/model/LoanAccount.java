package model;

import java.time.LocalDate;

public class LoanAccount extends Account {
    private double principal;
    private double annualRate;
    private int termInMonths;

    public LoanAccount(Customer owner, double balance, AccountStatus status, LocalDate openDate, double principal, double annualRate, int termInMonths){
        super(owner, balance, AccountStatus.ACTIVE, LocalDate.now());
        this.principal = principal;
        this.annualRate = annualRate;
        this.termInMonths = termInMonths;
    }

    public double getPrincipal(){
        return principal;
    }

    public void setPrincipal(double principal){
        this.principal = principal;
    }

    public double getAnnualRate(){
        return annualRate;
    }

    public void setAnnualRate(double annualRate){
        this.annualRate = annualRate;
    }

    public int getTermInMonths(){
        return termInMonths;
    }

    public void setTermInMonths(int termInMonths){
        this.termInMonths = termInMonths;
    }

    @Override 
    public void withdraw(double amount){
        throw new UnsupportedOperationException("LoanAccount khong ho tro rut tien");
    }

    @Override 
    public double calculateMonthlyInterest(){
        return principal * annualRate/12;
    }

    public double calculateMonthlyPayment(){
        double monthlyInterest = principal *annualRate/12;
        return (principal + monthlyInterest * termInMonths) / termInMonths;
    }
}

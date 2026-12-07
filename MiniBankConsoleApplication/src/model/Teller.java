package model;

import java.time.LocalDate;

public class Teller extends Employee {
    private int transactionCount;
    private double commision;

    public Teller(int transactionCount, double commision, int id, String fullName, int employeeId, double baseSalary, LocalDate hireDate){
        super(id, fullName, employeeId, baseSalary, hireDate);
        this.transactionCount = transactionCount;
        this.commision = commision;
    }

    public int getTransactionCount(){
        return transactionCount;
    }

    public void setTransactionCount(int transactionCount){
        this.transactionCount = transactionCount;
    }

    public double getCommission(){
        return commision;
    }

    public void setCommission(double commision){
        this.commision = commision;
    }

    @Override 
    public double calculateSalary(){
        return getBaseSalary() + transactionCount * commision;
    }

    @Override 
    public String getRole(){
        return "Teller";
    }
}

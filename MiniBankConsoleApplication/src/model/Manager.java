package model;

import java.time.LocalDate;

public class Manager extends Employee {
    private int transactionCount;
    private double allowance;
    private double salesBonus;

    public Manager(int transactionCount, double allowance, double salesBonus, int id, String fullName, int employeeId, double baseSalary, LocalDate hireDate){
        super(id, fullName, employeeId, baseSalary, hireDate);
        this.transactionCount= transactionCount;
        this.allowance = allowance;
        this.salesBonus = salesBonus;
    }

    public int getTransactionCount(){
        return transactionCount;
    }

    public void setTransactionCount(int transactionCount){
        this.transactionCount = transactionCount;
    }

    public double getAllowance(){
        return allowance;
    }

    public void setAllowance(double allowance){
        this.allowance = allowance;
    }

    public double getSalesBonus(){
        return salesBonus;
    }

    public void setSalesBonus(double salesBonus){
        this.salesBonus = salesBonus;
    }

    @Override 
    public double calculateSalary(){
        return getBaseSalary() + allowance + salesBonus;
    }

    @Override 
    public String getRole(){
        return "Manager";
    }
}

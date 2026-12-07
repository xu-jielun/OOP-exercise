package model;

import java.time.LocalDate;

public abstract class Employee extends Person {
    private int employeeId;
    private double baseSalary;
    private LocalDate hireDate;

    public Employee(int id, String fullName,int employeeId, double baseSalary, LocalDate hireDate){
        super(id, fullName);

        if(baseSalary < 0){
            throw new IllegalArgumentException("Salary couldn't be minus");
        }
        
        this.employeeId = employeeId;
        this.baseSalary = baseSalary;
        this.hireDate = hireDate;
    }

    public int getEmployeeId(){
        return employeeId;
    }

    public void setEmployeeId(int employeeId){
        this.employeeId = employeeId;
    }

    public double getBaseSalary(){
        return baseSalary;
    }

    public void setBaseSalary(double baseSalary) {
    if (baseSalary < 0) {
        throw new IllegalArgumentException("Salary cannot be negative");
    }
    this.baseSalary = baseSalary;
    }

    public LocalDate getHireDate(){
        return hireDate;
    }

    public void setHireDate(LocalDate hireDate){
        this.hireDate = hireDate;
    }

    @Override 
    public String getRole(){
        return "Employee";
    }

    public abstract double calculateSalary();
}

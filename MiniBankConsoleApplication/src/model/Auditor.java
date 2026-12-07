package model;

import java.time.LocalDate;

public class Auditor extends Employee {
    public Auditor(int id, String fullName, int employeeId, double baseSalary, LocalDate hireDate){
        super(id, fullName, employeeId, baseSalary, hireDate);
    }

    @Override 
    public double calculateSalary(){
        return getBaseSalary();
    }

    @Override 
    public String getRole(){
        return "Auditor";
    }

    public void reviewReport(){
        System.out.println("Review Report");
    }

    public void freezeAccount(){
        System.out.println("Freeze Account");
    }
}

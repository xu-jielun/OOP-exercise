public abstract class Employee {
    private String employeeID;
    private String fullName;
    private double basicSalary;

    public Employee(){
        basicSalary = 0;
    }

    public Employee(String employeeID, String fullName, double basicSalary){
        this.employeeID = employeeID;
        this.fullName = fullName;
        this.basicSalary = basicSalary;
    }

    public String employeeID(){
        return employeeID;
    }

    public void setEmployeeID(String employeeID){
        this.employeeID = employeeID;
    }

    public String fullName(){
        return fullName;
    }

    public void setFullName(String fullName){
        this.fullName = fullName;
    }

    public double getBasicSalary(){
        return basicSalary;
    }

    public void setBasicSalary(double basicSalary){
        this.basicSalary = basicSalary;
    }

    public void printInformation(){
        System.out.println("Employee ID: " + employeeID);
        System.out.println("Full Name: " + fullName);
    }

    public abstract double salaryCalculation();

    public abstract void work();
    
}
public class Tester extends Employee {
    private int numberOfErrorsFound;

    public Tester(){

    }

    public Tester(int numberOfErrorsFound, String EmployeeID, String fullName, double basicSalary){
        super(EmployeeID, fullName, basicSalary);
        this.numberOfErrorsFound = numberOfErrorsFound;
    }

    public int getNumberOfErrorsFound(){
        return numberOfErrorsFound;
    }

    public void setNumberOfErrorsFound(int numberOfErrorsFound){
        this.numberOfErrorsFound = numberOfErrorsFound;
    }

    @Override 
    public void work(){
        System.out.println("Kiem tra phan mem");
    }

    @Override 
    public double salaryCalculation(){
        return getBasicSalary() + numberOfErrorsFound * 50000;
    }
}

public class Manager extends Employee {
    private int yearsOfExperience;

    public Manager(){

    }

    public Manager(int yearsOfExperience, String employeeID, String fullName, double basicSalary){
        super(employeeID, fullName, basicSalary);
        this.yearsOfExperience = yearsOfExperience;
    }

    public int getYearsOfExperience(){
        return yearsOfExperience;
    }

    public void setYearsOfExperience(int yearsOfExperience){
        this.yearsOfExperience = yearsOfExperience;
    }

    @Override 
    public void work(){
        System.out.println("Quan ly tien do team");
    }

    @Override 
    public double salaryCalculation(){
        return getBasicSalary() + yearsOfExperience * 1000000;
    }
}

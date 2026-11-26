public class Programmer extends Employee{
    private int overtimeHours;

    public Programmer(){

    }

    public Programmer(int overtimeHours, String EmployeeID, String fullName, double basicSalary){
        super(EmployeeID, fullName, basicSalary);
        this.overtimeHours = overtimeHours;
    }

    public int getOvertimeHours(){
        return overtimeHours;
    }

    public void setOvertimeHours(int overtimeHours){
        this.overtimeHours = overtimeHours;
    }

    @Override 
    public void work(){
        System.out.println("Viet code va fix bug");
    }

    @Override 
    public double salaryCalculation(){
        return getBasicSalary() + overtimeHours * 200000;
    }
}

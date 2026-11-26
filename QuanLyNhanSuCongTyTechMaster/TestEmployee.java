public class TestEmployee {
    public static void main(String[] args) {
        Employee[] employees = {new Programmer(10, "NV01", "Nguyen Van A", 15000000),
            //new Tester(4, "NV02", "Nguyen Van B", 12000000),
            //new Manager(2, "NV03", "Nguyen Van C", 20000000)
        };

        for (Employee employee : employees) {
            employee.printInformation();
            System.out.printf(java.util.Locale.US,
                    "Luong co ban: " + employee.getBasicSalary());
                    System.out.println();
            System.out.println("Loai: " + employee.getClass().getSimpleName());
            System.out.print("Cong viec: ");
            employee.work();
            System.out.printf("Luong thuc linh: " + employee.salaryCalculation());
        }
    }
}
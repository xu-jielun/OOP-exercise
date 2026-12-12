package test;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import org.junit.jupiter.api.Test;
import model.*;

class EmployeeTest {
    @Test
    void tellerSalaryIsBasePlusCommission(){
        Teller t = new Teller(10, 5000, 1, "T", 1, 1_000_000, LocalDate.of(2024, 1, 1));
        assertEquals(1_050_000, t.calculateSalary(), 0.001);
    }

    @Test
    void managerSalaryIsBasePlusAllowancePlusBonus(){
        Manager m = new Manager(5, 2_000_000, 3_000_000, 2, "M", 2, 10_000_000, LocalDate.of(2024, 1, 1));
        assertEquals(15_000_000, m.calculateSalary(), 0.001);
    }

    @Test
    void auditorSalaryIsBase(){
        Auditor a = new Auditor(3, "A", 3, 8_000_000, LocalDate.of(2024, 1, 1));
        assertEquals(8_000_000, a.calculateSalary(), 0.001);
    }

    @Test
    void negativeBaseSalaryIsRejected(){
        assertThrows(IllegalArgumentException.class, () -> new Auditor(3, "A", 3, -1, LocalDate.of(2024, 1, 1)));
    }

    @Test
    void polymorphicRolesAndSalaries(){
        Employee[] list = {
            new Teller(1, 1000, 1, "T", 1, 1000, LocalDate.of(2024, 1, 1)),
            new Manager(1, 100, 200, 2, "M", 2, 1000, LocalDate.of(2024, 1, 1)),
            new Auditor(3, "A", 3, 1000, LocalDate.of(2024, 1, 1))
        };
        String[] roles = {"Teller", "Manager", "Auditor"};
        double[] salaries = {2000, 1300, 1000};
        for (int i = 0; i < list.length; i++) {
            assertEquals(roles[i], list[i].getRole());
            assertEquals(salaries[i], list[i].calculateSalary(), 0.001);
        }
    }
}

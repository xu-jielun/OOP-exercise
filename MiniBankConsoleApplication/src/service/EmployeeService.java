package service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import exception.BankException;
import model.Auditor;
import model.Employee;
import model.Manager;
import model.Teller;
import util.MoneyFormat;

public class EmployeeService {
    private final Bank bank;

    public EmployeeService(Bank bank){
        this.bank = bank;
    }

    public void addTeller(int id, String fullName, double baseSalary, LocalDate hireDate, int transactionCount, double commission) throws BankException {
        register(id, () -> new Teller(transactionCount, commission, id, fullName, id, baseSalary, hireDate));
    }

    public void addManager(int id, String fullName, double baseSalary, LocalDate hireDate, int transactionCount, double allowance, double salesBonus) throws BankException {
        register(id, () -> new Manager(transactionCount, allowance, salesBonus, id, fullName, id, baseSalary, hireDate));
    }

    public void addAuditor(int id, String fullName, double baseSalary, LocalDate hireDate) throws BankException {
        register(id, () -> new Auditor(id, fullName, id, baseSalary, hireDate));
    }

    public boolean remove(int employeeId){
        return bank.getEmployees().remove(String.valueOf(employeeId));
    }

    public List<Employee> findByRole(String role){
        List<Employee> result = new ArrayList<>();
        for (Employee e : bank.getEmployees().findAll()) {
            if (e.getRole().equalsIgnoreCase(role == null ? "" : role.trim())) {
                result.add(e);
            }
        }
        return result;
    }

    public List<String> payrollLines(){
        List<String> lines = new ArrayList<>();
        for (Employee e : bank.getEmployees().findAll()) {
            lines.add(e.getRole() + " - " + e.getFullName() + ": " + MoneyFormat.format(e.calculateSalary()));
        }
        return lines;
    }

    public Map<String, Double> payrollByRole(){
        Map<String, Double> totals = new TreeMap<>();
        for (Employee e : bank.getEmployees().findAll()) {
            totals.merge(e.getRole(), e.calculateSalary(), Double::sum);
        }
        return totals;
    }

    private void register(int id, java.util.function.Supplier<Employee> creator) throws BankException {
        if (bank.getEmployees().findById(String.valueOf(id)) != null) {
            throw new BankException("Ma nhan vien da ton tai");
        }
        try {
            bank.getEmployees().add(creator.get());
        } catch (IllegalArgumentException e) {
            throw new BankException(e.getMessage());
        }
    }
}

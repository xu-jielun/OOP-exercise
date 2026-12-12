package service;

import java.util.ArrayList;
import java.util.List;
import model.Account;
import model.Customer;
import model.Employee;
import repository.IRepository;
import repository.InMemoryRepository;

public class Bank {
    private static Bank instance;
    private IRepository<Customer> customers;
    private IRepository<Account> accounts;
    private IRepository<Employee> employees;
    private final List<INotifier> notifiers = new ArrayList<>();

    private Bank(){
        clear();
    }

    public static synchronized Bank getInstance(){
        if (instance == null) {
            instance = new Bank();
        }
        return instance;
    }

    public final void clear(){
        customers = new InMemoryRepository<>(c -> String.valueOf(c.getId()));
        accounts = new InMemoryRepository<>(a -> String.valueOf(a.getAccountNumber()));
        employees = new InMemoryRepository<>(e -> String.valueOf(e.getEmployeeId()));
        notifiers.clear();
    }

    public IRepository<Customer> getCustomers(){
        return customers;
    }

    public IRepository<Account> getAccounts(){
        return accounts;
    }

    public IRepository<Employee> getEmployees(){
        return employees;
    }

    public void addNotifier(INotifier notifier){
        notifiers.add(notifier);
    }

    public void broadcast(Customer c, String message){
        for (INotifier n : notifiers) {
            n.notify(c, message);
        }
    }
}

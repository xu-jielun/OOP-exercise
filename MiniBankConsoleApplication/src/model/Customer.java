package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Customer extends Person {
    private CustomerType customerType;
    private String nationalId;
    private List<Account> accounts = new ArrayList<>();

    public Customer(int id, String fullName, CustomerType customerType){
        super(id, fullName);
        this.customerType = customerType;
    }

    @Override
    public String getRole(){
        return "Customer";
    }

    public CustomerType getCustomerType() {
        return customerType;
    }

    public void setCustomerType(CustomerType customerType) {
        this.customerType = customerType;
    }

    public String getNationalId() {
        return nationalId;
    }

    public void setNationalId(String nationalId) {
        this.nationalId = nationalId;
    }

    public List<Account> getAccounts(){
        return Collections.unmodifiableList(accounts);
    }

    public void openAccount(Account account){
        accounts.add(account);
    }

    public void closeAccount(Account account){
        accounts.remove(account);
    }

    public double getTotalBalance(){
        double total = 0;
        for (Account account : accounts){
            total += account.getBalance();
        }
        return total;
    }
}

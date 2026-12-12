package service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import exception.BankException;
import model.Customer;
import model.CustomerType;

public class CustomerService {
    public static final double SILVER_THRESHOLD = 100_000_000;
    public static final double GOLD_THRESHOLD = 500_000_000;
    public static final double VIP_THRESHOLD = 1_000_000_000;

    private final Bank bank;

    public CustomerService(Bank bank){
        this.bank = bank;
    }

    public static CustomerType tierFor(double totalBalance){
        if (totalBalance >= VIP_THRESHOLD) {
            return CustomerType.VIP;
        }
        if (totalBalance >= GOLD_THRESHOLD) {
            return CustomerType.GOLD;
        }
        if (totalBalance >= SILVER_THRESHOLD) {
            return CustomerType.SILVER;
        }
        return CustomerType.STANDARD;
    }

    public void add(int id, String fullName, String nationalId, String phone, CustomerType type) throws BankException {
        if (fullName == null || fullName.isBlank()) {
            throw new BankException("Ten khach hang khong duoc de trong");
        }
        if (bank.getCustomers().findById(String.valueOf(id)) != null) {
            throw new BankException("Ma khach hang da ton tai");
        }
        Customer c = new Customer(id, fullName.trim(), type == null ? CustomerType.STANDARD : type);
        c.setNationalId(nationalId);
        c.setPhone(phone);
        bank.getCustomers().add(c);
    }

    public void update(int id, String phone, String address) throws BankException {
        Customer c = require(id);
        if (phone != null && !phone.isBlank()) {
            c.setPhone(phone.trim());
        }
        if (address != null && !address.isBlank()) {
            c.setAddress(address.trim());
        }
    }

    public void remove(int id) throws BankException {
        Customer c = require(id);
        if (!c.getAccounts().isEmpty()) {
            throw new BankException("Khach hang con tai khoan, khong the xoa");
        }
        bank.getCustomers().remove(String.valueOf(id));
    }

    public List<Customer> search(String keyword){
        List<Customer> result = new ArrayList<>();
        if (keyword == null || keyword.isBlank()) {
            return result;
        }
        String raw = keyword.trim();
        String lower = raw.toLowerCase();
        for (Customer c : bank.getCustomers().findAll()) {
            boolean byName = c.getFullName() != null && c.getFullName().toLowerCase().contains(lower);
            boolean byNationalId = c.getNationalId() != null && c.getNationalId().equalsIgnoreCase(raw);
            boolean byPhone = c.getPhone() != null && c.getPhone().equals(raw);
            if (byName || byNationalId || byPhone) {
                result.add(c);
            }
        }
        return result;
    }

    public List<Customer> listSortedByName(){
        List<Customer> list = bank.getCustomers().findAll();
        list.sort(Comparator.comparing(Customer::getFullName, String.CASE_INSENSITIVE_ORDER));
        return list;
    }

    public List<Customer> listSortedByAssets(){
        List<Customer> list = bank.getCustomers().findAll();
        list.sort(Comparator.comparingDouble(Customer::getTotalBalance).reversed());
        return list;
    }

    public void refreshTier(Customer c){
        c.setCustomerType(tierFor(c.getTotalBalance()));
    }

    public void refreshAllTiers(){
        for (Customer c : bank.getCustomers().findAll()) {
            refreshTier(c);
        }
    }

    private Customer require(int id) throws BankException {
        Customer c = bank.getCustomers().findById(String.valueOf(id));
        if (c == null) {
            throw new BankException("Khong tim thay khach hang");
        }
        return c;
    }
}

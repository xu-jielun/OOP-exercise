package service;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import model.Account;
import model.Customer;
import model.IReportable;
import model.Transaction;
import util.MoneyFormat;

public class ReportService implements IReportable {
    public static final double ABNORMAL_THRESHOLD = 100_000_000;
    public static final int TOP_CUSTOMERS = 5;

    private final Bank bank;

    public ReportService(Bank bank){
        this.bank = bank;
    }

    public List<Customer> topCustomers(){
        List<Customer> list = bank.getCustomers().findAll();
        list.sort(Comparator.comparingDouble(Customer::getTotalBalance).reversed());
        return new ArrayList<>(list.subList(0, Math.min(TOP_CUSTOMERS, list.size())));
    }

    public Map<String, Double> balanceByAccountType(){
        Map<String, Double> totals = new TreeMap<>();
        for (Account a : bank.getAccounts().findAll()) {
            totals.merge(a.getClass().getSimpleName(), a.getBalance(), Double::sum);
        }
        return totals;
    }

    public List<Transaction> abnormalTransactions(){
        List<Transaction> result = new ArrayList<>();
        for (Account a : bank.getAccounts().findAll()) {
            for (Transaction t : a.getTransactions()) {
                if (t.getAmount() > ABNORMAL_THRESHOLD) {
                    result.add(t);
                }
            }
        }
        result.sort(null);
        return result;
    }

    @Override
    public String generateReport(){
        StringBuilder sb = new StringBuilder();
        sb.append("=== TOP ").append(TOP_CUSTOMERS).append(" KHACH HANG ===\n");
        for (Customer c : topCustomers()) {
            sb.append(c.getFullName()).append(": ").append(MoneyFormat.format(c.getTotalBalance())).append("\n");
        }
        sb.append("=== TONG SO DU THEO LOAI TAI KHOAN ===\n");
        for (Map.Entry<String, Double> e : balanceByAccountType().entrySet()) {
            sb.append(e.getKey()).append(": ").append(MoneyFormat.format(e.getValue())).append("\n");
        }
        sb.append("=== GIAO DICH BAT THUONG (> ").append(MoneyFormat.format(ABNORMAL_THRESHOLD)).append(") ===\n");
        for (Transaction t : abnormalTransactions()) {
            sb.append(t).append("\n");
        }
        return sb.toString();
    }

    public void exportToFile(String path) throws IOException {
        Files.write(Paths.get(path), generateReport().getBytes(StandardCharsets.UTF_8));
    }
}

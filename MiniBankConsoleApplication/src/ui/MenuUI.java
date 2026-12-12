package ui;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import exception.BankException;
import model.Account;
import model.AccountType;
import model.Customer;
import model.CustomerType;
import model.Employee;
import model.Transaction;
import service.AccountService;
import service.Bank;
import service.CustomerService;
import service.EmailNotifier;
import service.EmployeeService;
import service.PushNotifier;
import service.ReportService;
import service.SmsNotifier;
import service.TransactionService;
import util.InputHelper;
import util.MoneyFormat;

public class MenuUI {
    private interface Action {
        void run() throws BankException;
    }

    private final InputHelper in = new InputHelper(new Scanner(System.in));
    private final Bank bank = Bank.getInstance();
    private final CustomerService customerService = new CustomerService(bank);
    private final EmployeeService employeeService = new EmployeeService(bank);
    private final AccountService accountService = new AccountService(bank);
    private final TransactionService transactionService = new TransactionService(bank);
    private final ReportService reportService = new ReportService(bank);

    public MenuUI(){
        bank.addNotifier(new SmsNotifier());
        bank.addNotifier(new EmailNotifier());
        bank.addNotifier(new PushNotifier());
    }

    public void run(){
        int choice;
        do {
            System.out.println("===== MINIBANK =====");
            System.out.println("1. Khach hang");
            System.out.println("2. Nhan vien");
            System.out.println("3. Tai khoan");
            System.out.println("4. Giao dich");
            System.out.println("5. Xu ly cuoi thang");
            System.out.println("6. Bao cao");
            System.out.println("0. Thoat");
            choice = in.readInt("Chon: ");
            switch (choice) {
                case 1: customerMenu(); break;
                case 2: employeeMenu(); break;
                case 3: accountMenu(); break;
                case 4: transactionMenu(); break;
                case 5: safe(this::monthEnd); break;
                case 6: reportMenu(); break;
                case 0: System.out.println("Tam biet"); break;
                default: System.out.println("Lua chon khong hop le");
            }
        } while (choice != 0);
    }

    private void safe(Action action){
        try {
            action.run();
        } catch (BankException e) {
            System.out.println("Loi: " + e.getMessage());
        } catch (RuntimeException e) {
            System.out.println("Du lieu khong hop le: " + e.getMessage());
        }
    }

    private void customerMenu(){
        int c;
        do {
            System.out.println("--- KHACH HANG ---");
            System.out.println("1. Them");
            System.out.println("2. Sua (SDT, dia chi)");
            System.out.println("3. Xoa");
            System.out.println("4. Tim (ten, CCCD, SDT)");
            System.out.println("5. Danh sach theo ten");
            System.out.println("6. Danh sach theo tong tai san");
            System.out.println("0. Quay lai");
            c = in.readInt("Chon: ");
            switch (c) {
                case 1: safe(this::addCustomer); break;
                case 2: safe(this::updateCustomer); break;
                case 3: safe(this::removeCustomer); break;
                case 4: safe(this::searchCustomer); break;
                case 5: printCustomers(customerService.listSortedByName()); break;
                case 6: printCustomers(customerService.listSortedByAssets()); break;
                case 0: break;
                default: System.out.println("Lua chon khong hop le");
            }
        } while (c != 0);
    }

    private void addCustomer() throws BankException {
        int id = in.readInt("Ma khach hang: ");
        String name = in.readString("Ho ten: ");
        String nationalId = in.readString("CCCD: ");
        String phone = in.readString("SDT: ");
        CustomerType type = CustomerType.valueOf(in.readString("Hang (STANDARD/SILVER/GOLD/VIP): ").toUpperCase());
        customerService.add(id, name, nationalId, phone, type);
        System.out.println("Da them khach hang");
    }

    private void updateCustomer() throws BankException {
        int id = in.readInt("Ma khach hang: ");
        String phone = in.readString("SDT moi (bo trong neu giu nguyen): ");
        String address = in.readString("Dia chi moi (bo trong neu giu nguyen): ");
        customerService.update(id, phone, address);
        System.out.println("Da cap nhat");
    }

    private void removeCustomer() throws BankException {
        customerService.remove(in.readInt("Ma khach hang: "));
        System.out.println("Da xoa");
    }

    private void searchCustomer(){
        printCustomers(customerService.search(in.readString("Ten / CCCD / SDT: ")));
    }

    private void printCustomers(List<Customer> list){
        if (list.isEmpty()) {
            System.out.println("Khong co khach hang");
            return;
        }
        for (Customer c : list) {
            System.out.println(c + " | Hang: " + c.getCustomerType() + " | Tong so du: " + MoneyFormat.format(c.getTotalBalance()));
        }
    }

    private void employeeMenu(){
        int c;
        do {
            System.out.println("--- NHAN VIEN ---");
            System.out.println("1. Them Teller");
            System.out.println("2. Them Manager");
            System.out.println("3. Them Auditor");
            System.out.println("4. Xoa");
            System.out.println("5. Tim theo vai tro");
            System.out.println("6. Tinh luong toan bo");
            System.out.println("7. Thong ke quy luong theo vai tro");
            System.out.println("0. Quay lai");
            c = in.readInt("Chon: ");
            switch (c) {
                case 1: safe(this::addTeller); break;
                case 2: safe(this::addManager); break;
                case 3: safe(this::addAuditor); break;
                case 4: safe(this::removeEmployee); break;
                case 5: findEmployees(); break;
                case 6: printLines(employeeService.payrollLines()); break;
                case 7: printPayrollByRole(); break;
                case 0: break;
                default: System.out.println("Lua chon khong hop le");
            }
        } while (c != 0);
    }

    private void addTeller() throws BankException {
        int id = in.readInt("Ma nhan vien: ");
        String name = in.readString("Ho ten: ");
        double salary = in.readDouble("Luong co ban: ");
        LocalDate hireDate = in.readDate("Ngay vao lam (yyyy-MM-dd): ");
        int count = in.readInt("So giao dich: ");
        double commission = in.readDouble("Hoa hong moi giao dich: ");
        employeeService.addTeller(id, name, salary, hireDate, count, commission);
        System.out.println("Da them Teller");
    }

    private void addManager() throws BankException {
        int id = in.readInt("Ma nhan vien: ");
        String name = in.readString("Ho ten: ");
        double salary = in.readDouble("Luong co ban: ");
        LocalDate hireDate = in.readDate("Ngay vao lam (yyyy-MM-dd): ");
        int count = in.readInt("So giao dich: ");
        double allowance = in.readDouble("Phu cap: ");
        double bonus = in.readDouble("Thuong doanh so: ");
        employeeService.addManager(id, name, salary, hireDate, count, allowance, bonus);
        System.out.println("Da them Manager");
    }

    private void addAuditor() throws BankException {
        int id = in.readInt("Ma nhan vien: ");
        String name = in.readString("Ho ten: ");
        double salary = in.readDouble("Luong co ban: ");
        LocalDate hireDate = in.readDate("Ngay vao lam (yyyy-MM-dd): ");
        employeeService.addAuditor(id, name, salary, hireDate);
        System.out.println("Da them Auditor");
    }

    private void removeEmployee(){
        boolean removed = employeeService.remove(in.readInt("Ma nhan vien: "));
        System.out.println(removed ? "Da xoa" : "Khong tim thay");
    }

    private void findEmployees(){
        List<Employee> list = employeeService.findByRole(in.readString("Vai tro (Teller/Manager/Auditor): "));
        if (list.isEmpty()) {
            System.out.println("Khong co nhan vien");
            return;
        }
        for (Employee e : list) {
            System.out.println(e);
        }
    }

    private void printPayrollByRole(){
        for (Map.Entry<String, Double> e : employeeService.payrollByRole().entrySet()) {
            System.out.println(e.getKey() + ": " + MoneyFormat.format(e.getValue()));
        }
    }

    private void printLines(List<String> lines){
        if (lines.isEmpty()) {
            System.out.println("Khong co du lieu");
            return;
        }
        for (String line : lines) {
            System.out.println(line);
        }
    }

    private void accountMenu(){
        int c;
        do {
            System.out.println("--- TAI KHOAN ---");
            System.out.println("1. Mo tai khoan");
            System.out.println("2. Dong tai khoan");
            System.out.println("3. Dong bang");
            System.out.println("4. Mo bang");
            System.out.println("5. Xem theo so tai khoan");
            System.out.println("6. Tim theo ten chu tai khoan");
            System.out.println("0. Quay lai");
            c = in.readInt("Chon: ");
            switch (c) {
                case 1: safe(this::openAccount); break;
                case 2: safe(this::closeAccount); break;
                case 3: safe(this::freezeAccount); break;
                case 4: safe(this::unfreezeAccount); break;
                case 5: safe(this::showAccount); break;
                case 6: showAccountsByOwner(); break;
                case 0: break;
                default: System.out.println("Lua chon khong hop le");
            }
        } while (c != 0);
    }

    private void openAccount() throws BankException {
        AccountType type = AccountType.valueOf(in.readString("Loai (SAVING/CHECKING/CREDIT/LOAN): ").toUpperCase());
        int customerId = in.readInt("Ma khach hang: ");
        String[] prompts = type.getPrompts();
        double[] params = new double[prompts.length];
        for (int i = 0; i < prompts.length; i++) {
            params[i] = in.readDouble(prompts[i] + ": ");
        }
        int number = accountService.open(type, customerId, params);
        System.out.println("Da mo tai khoan so " + number);
    }

    private void closeAccount() throws BankException {
        accountService.close(in.readInt("So tai khoan: "));
        System.out.println("Da dong tai khoan");
    }

    private void freezeAccount() throws BankException {
        accountService.freeze(in.readInt("So tai khoan: "));
        System.out.println("Da dong bang");
    }

    private void unfreezeAccount() throws BankException {
        accountService.unfreeze(in.readInt("So tai khoan: "));
        System.out.println("Da mo bang");
    }

    private void showAccount() throws BankException {
        System.out.println(accountService.searchAccount(in.readInt("So tai khoan: ")).generateReport());
    }

    private void showAccountsByOwner(){
        List<Account> list = accountService.searchAccount(in.readString("Ten chu tai khoan: "));
        if (list.isEmpty()) {
            System.out.println("Khong tim thay");
            return;
        }
        for (Account a : list) {
            System.out.println(a.generateReport());
        }
    }

    private void transactionMenu(){
        int c;
        do {
            System.out.println("--- GIAO DICH ---");
            System.out.println("1. Nap tien");
            System.out.println("2. Rut tien");
            System.out.println("3. Chuyen khoan");
            System.out.println("4. Sao ke");
            System.out.println("0. Quay lai");
            c = in.readInt("Chon: ");
            switch (c) {
                case 1: safe(this::deposit); break;
                case 2: safe(this::withdraw); break;
                case 3: safe(this::transfer); break;
                case 4: safe(this::statement); break;
                case 0: break;
                default: System.out.println("Lua chon khong hop le");
            }
        } while (c != 0);
    }

    private void deposit() throws BankException {
        int number = in.readInt("So tai khoan: ");
        transactionService.deposit(number, in.readDouble("So tien: "));
        System.out.println("Nap tien thanh cong");
    }

    private void withdraw() throws BankException {
        int number = in.readInt("So tai khoan: ");
        transactionService.withdraw(number, in.readDouble("So tien: "));
        System.out.println("Rut tien thanh cong");
    }

    private void transfer() throws BankException {
        int from = in.readInt("Tu tai khoan: ");
        int to = in.readInt("Den tai khoan: ");
        double amount = in.readDouble("So tien: ");
        String note = in.readString("Ghi chu: ");
        transactionService.transfer(from, to, amount, note);
        System.out.println("Chuyen khoan thanh cong");
    }

    private void statement() throws BankException {
        int number = in.readInt("So tai khoan: ");
        LocalDate from = in.readDate("Tu ngay (yyyy-MM-dd): ");
        LocalDate to = in.readDate("Den ngay (yyyy-MM-dd): ");
        List<Transaction> list = transactionService.statement(number, from, to);
        if (list.isEmpty()) {
            System.out.println("Khong co giao dich");
            return;
        }
        for (Transaction t : list) {
            System.out.println(t);
        }
    }

    private void monthEnd(){
        double total = accountService.runMonthEnd();
        System.out.println("Da xu ly lai cuoi thang, tong lai ghi nhan: " + MoneyFormat.format(total));
    }

    private void reportMenu(){
        int c;
        do {
            System.out.println("--- BAO CAO ---");
            System.out.println("1. Top 5 khach hang");
            System.out.println("2. Tong so du theo loai tai khoan");
            System.out.println("3. Giao dich bat thuong");
            System.out.println("4. In bao cao day du");
            System.out.println("5. Xuat bao cao ra file");
            System.out.println("0. Quay lai");
            c = in.readInt("Chon: ");
            switch (c) {
                case 1: printCustomers(reportService.topCustomers()); break;
                case 2: printBalanceByType(); break;
                case 3: printTransactions(reportService.abnormalTransactions()); break;
                case 4: System.out.println(reportService.generateReport()); break;
                case 5: safe(this::exportReport); break;
                case 0: break;
                default: System.out.println("Lua chon khong hop le");
            }
        } while (c != 0);
    }

    private void printBalanceByType(){
        for (Map.Entry<String, Double> e : reportService.balanceByAccountType().entrySet()) {
            System.out.println(e.getKey() + ": " + MoneyFormat.format(e.getValue()));
        }
    }

    private void printTransactions(List<Transaction> list){
        if (list.isEmpty()) {
            System.out.println("Khong co giao dich bat thuong");
            return;
        }
        for (Transaction t : list) {
            System.out.println(t);
        }
    }

    private void exportReport() throws BankException {
        String path = in.readString("Ten file (vd report.txt): ");
        try {
            reportService.exportToFile(path);
            System.out.println("Da xuat bao cao ra " + path);
        } catch (IOException e) {
            throw new BankException("Khong ghi duoc file");
        }
    }
}

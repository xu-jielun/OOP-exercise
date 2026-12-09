package ui;

import java.time.LocalDate;
import exception.*;
import model.*;

public class Main {
    public static void main(String[] args) {
        Customer c = new Customer(1, "Nguyen Van A", CustomerType.STANDARD);
        CheckingAccount a = new CheckingAccount(c, 1000000, 500000);
        SavingAccount b = new SavingAccount(c, 2000000, 0.06, 6, 100000);

        try {
            a.deposit(200000);
            System.out.println("Sau nap: " + a.getBalance());

            a.withdraw(300000);
            System.out.println("Sau rut: " + a.getBalance());

            a.transfer(b, 100000, "Chuyen thu");
            System.out.println("Sau chuyen: a=" + a.getBalance() + ", b=" + b.getBalance());

            try {
                a.withdraw(5000000);
            } catch (InsufficientFundsException e) {
                System.out.println("Loi dung: " + e.getMessage());
            }

            System.out.println("Sao ke cua a:");
            for (Transaction t : a.getStatement(LocalDate.now().minusDays(1), LocalDate.now())) {
                System.out.println(t);
            }
        } catch (BankException e) {
            System.out.println("Loi: " + e.getMessage());
        }
    }
}
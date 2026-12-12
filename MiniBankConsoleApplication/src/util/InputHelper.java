package util;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class InputHelper {
    private final Scanner scanner;

    public InputHelper(Scanner scanner){
        this.scanner = scanner;
    }

    public String readString(String prompt){
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    public int readInt(String prompt){
        while (true) {
            try {
                return Integer.parseInt(readString(prompt));
            } catch (NumberFormatException e) {
                System.out.println("Vui long nhap so nguyen hop le");
            }
        }
    }

    public double readDouble(String prompt){
        while (true) {
            try {
                return Double.parseDouble(readString(prompt));
            } catch (NumberFormatException e) {
                System.out.println("Vui long nhap so hop le");
            }
        }
    }

    public LocalDate readDate(String prompt){
        while (true) {
            try {
                return LocalDate.parse(readString(prompt));
            } catch (DateTimeParseException e) {
                System.out.println("Vui long nhap ngay dang yyyy-MM-dd");
            }
        }
    }
}

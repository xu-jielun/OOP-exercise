import java.util.ArrayList;
import java.util.Scanner;

public class TestEmployee {
    public static void main(String[] args) {
        ArrayList<Employee> ds = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        int chon;

        do {
            System.out.println("===== MENU =====");
            System.out.println("1. Them nhan vien");
            System.out.println("2. Hien thi danh sach");
            System.out.println("3. Tim kiem");
            System.out.println("4. Cap nhat");
            System.out.println("5. Xoa");
            System.out.println("6. Bang luong va cong viec");
            System.out.println("7. Thoat");
            System.out.print("Chon: ");
            chon = Integer.parseInt(sc.nextLine());

            switch (chon) {
                case 1: 
                themNhanVien(ds, sc);
                break;

                case 2: 
                hienThiDanhSach(ds);
                break;

                case 3: 
                timKiem(ds, sc);
                break;

                case 4: 
                capNhat(ds, sc);
                break;

                case 5: 
                xoa(ds, sc);
                break;

                case 6: 
                bangLuongCongViec(ds);
                break;

                case 7: System.out.println("Tam biet"); break;
                default: System.out.println("Lua chon khong hop le");
            }
        } while (chon != 7);
    }

private static void themNhanVien(ArrayList<Employee> ds, Scanner sc) {
    System.out.print("Chon chuc vu (LTV/KTV/TDA): ");
    String chucVu = sc.nextLine().trim().toUpperCase();

    if (!chucVu.equals("LTV") && !chucVu.equals("KTV") && !chucVu.equals("TDA")) {
        System.out.println("Chuc vu khong hop le");
        return;
    }

    System.out.print("Ma NV: ");
    String ma = sc.nextLine();
    System.out.print("Ho ten: ");
    String ten = sc.nextLine();
    System.out.print("Luong co ban: ");
    double luong = Double.parseDouble(sc.nextLine());

    if (chucVu.equals("LTV")) {
        System.out.print("So gio OT: ");
        int gio = Integer.parseInt(sc.nextLine());
        ds.add(new Programmer(gio, ma, ten, luong));
    } else if (chucVu.equals("KTV")) {
        System.out.print("So loi phat hien: ");
        int loi = Integer.parseInt(sc.nextLine());
        ds.add(new Tester(loi, ma, ten, luong));
    } else {
        System.out.print("So nam kinh nghiem: ");
        int nam = Integer.parseInt(sc.nextLine());
        ds.add(new Manager(nam, ma, ten, luong));
    }

    System.out.println("Da them nhan vien");
}

private static void hienThiDanhSach(ArrayList<Employee> ds) {
    if (ds.isEmpty()) {
        System.out.println("Danh sach rong");
        return;
    }

    for (Employee nv : ds) {
        nv.printInformation();
        System.out.println("Luong thuc linh: "
                + String.format("%,.0f", nv.salaryCalculation()) + " VND");
        System.out.println("-----");
    }
}

private static void timKiem(ArrayList<Employee> ds, Scanner sc) {
    System.out.print("Nhap ma hoac ten can tim: ");
    String tuKhoa = sc.nextLine().trim().toLowerCase();

    if (tuKhoa.isEmpty()) {
        System.out.println("Chua nhap tu khoa");
        return;
    }

    boolean thay = false;
    for (Employee nv : ds) {
        if (nv.employeeID().toLowerCase().equals(tuKhoa)
                || nv.fullName().toLowerCase().contains(tuKhoa)) {
            nv.printInformation();
            System.out.println("-----");
            thay = true;
        }
    }

    if (!thay) {
        System.out.println("Khong tim thay");
    }
}

private static Employee timTheoMa(ArrayList<Employee> ds, String ma) {
    for (Employee nv : ds) {
        if (nv.employeeID().equalsIgnoreCase(ma)) {
            return nv;
        }
    }
    return null;
}

private static void capNhat(ArrayList<Employee> ds, Scanner sc) {
    System.out.print("Nhap ma NV can sua: ");
    String ma = sc.nextLine().trim();

    Employee nv = timTheoMa(ds, ma);
    if (nv == null) {
        System.out.println("Khong tim thay");
        return;
    }

    System.out.print("Luong co ban moi: ");
    double luongMoi = Double.parseDouble(sc.nextLine());
    if (luongMoi < 0) {
        System.out.println("Luong khong duoc am");
        return;
    }

    nv.setBasicSalary(luongMoi);
    System.out.println("Da cap nhat");
}

private static void xoa(ArrayList<Employee> ds, Scanner sc) {
    System.out.print("Nhap ma NV can xoa: ");
    String ma = sc.nextLine().trim();

    Employee nv = timTheoMa(ds, ma);
    if (nv == null) {
        System.out.println("Khong tim thay");
        return;
    }

    ds.remove(nv);
    System.out.println("Da xoa nhan vien " + nv.fullName());
}

private static void bangLuongCongViec(ArrayList<Employee> ds) {
    if (ds.isEmpty()) {
        System.out.println("Danh sach rong");
        return;
    }

    for (Employee nv : ds) {
        nv.printInformation();
        System.out.println("Loai: " + nv.getClass().getSimpleName());
        System.out.print("Cong viec: ");
        nv.work();
        System.out.println("Thuc linh: "
                + String.format("%,.0f", nv.salaryCalculation()) + " VND");
        System.out.println("-----");
    }
}
}
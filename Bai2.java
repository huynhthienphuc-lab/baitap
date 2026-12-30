package Phần1;
import java.util.Scanner;
public class Bai2 {
    class Employee {
    String hoTen;
    String canCuoc;

    // Constructor
    Employee(String hoTen, String canCuoc) {
        this.hoTen = hoTen;
        this.canCuoc = canCuoc;
    }

    // Phương thức nhập
    void nhap() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap ho ten: ");
        hoTen = sc.nextLine();

        System.out.print("Nhap can cuoc cong dan: ");
        canCuoc = sc.nextLine();
    }

    // Phương thức xuất
    void xuat() {
        System.out.println("Ho ten: " + hoTen);
        System.out.println("Can cuoc: " + canCuoc);
    }
}

public class Main {
    public static void main(String[] args) {
        Employee nv = new Employee("", "");
        nv.nhap();
        nv.xuat();
    }
}

    }


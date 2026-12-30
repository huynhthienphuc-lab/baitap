package Phần2;
import java.util.ArrayList;
import java.util.Scanner;

public class Bai2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<Double> ds = new ArrayList<>();

        System.out.print("Nhap so luong phan tu n: ");
        int n = sc.nextInt();

        // Nhap danh sach
        for (int i = 0; i < n; i++) {
            System.out.print("Nhap so thu " + (i + 1) + ": ");
            double x = sc.nextDouble();
            ds.add(x);
        }

        // Xuat danh sach
        System.out.println("Danh sach: " + ds);

        // Tinh tong
        double tong = 0;
        for (double x : ds) {
            tong += x;
        }

        System.out.println("Tong cac phan tu: " + tong);

        // Tinh trung binh cong
        if (n > 0) {
            double tbc = tong / n;
            System.out.println("Trung binh cong: " + tbc);
        } else {
            System.out.println("Danh sach rong!");
        }

        sc.close();
    }
}

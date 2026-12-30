package Phần2;
import java.util.ArrayList;
import java.util.Scanner;

public class Bai1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<Integer> ds = new ArrayList<>();

        System.out.print("Nhap so luong phan tu n: ");
        int n = sc.nextInt();

        // Nhap danh sach
        for (int i = 0; i < n; i++) {
            System.out.print("Nhap phan tu thu " + (i + 1) + ": ");
            int x = sc.nextInt();
            ds.add(x);
        }

        // Hien thi danh sach
        System.out.println("Danh sach vua nhap: " + ds);

        // Hien thi so luong phan tu
        System.out.println("So luong phan tu: " + ds.size());

        sc.close();
    }
}

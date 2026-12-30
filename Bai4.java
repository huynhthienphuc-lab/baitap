package Phần2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Bai4 {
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

        // Sap xep tang dan
        Collections.sort(ds);

        System.out.println("Danh sach tang dan: " + ds);

        // Sap xep giam dan
        Collections.reverse(ds);

        System.out.println("Danh sach giam dan: " + ds);

        sc.close();
    }
}

package Phần1;
import java.util.Scanner;
public class Bai7 {

class SanPham {
    String tenSp;
    double donGia;
    double giamGia;

    static Scanner sc = new Scanner(System.in);

    // Tinh thue nhap khau
    public double getThueNhapKhau() {
        return donGia * 0.1;
    }

    // Nhap thong tin
    public void nhap() {
        System.out.print("Nhap ten san pham: ");
        tenSp = sc.nextLine();

        System.out.print("Nhap don gia: ");
        donGia = sc.nextDouble();

        System.out.print("Nhap giam gia: ");
        giamGia = sc.nextDouble();

        sc.nextLine();
    }

    // Xuat thong tin
    public void xuat() {
        System.out.println("Ten san pham: " + tenSp);
        System.out.println("Don gia: " + donGia);
        System.out.println("Giam gia: " + giamGia);
        System.out.println("Thue nhap khau: " + getThueNhapKhau());
    }
}

public class Main {
    public static void main(String[] args) {

        // Tao 2 doi tuong
        SanPham sp1 = new SanPham();
        SanPham sp2 = new SanPham();

        // Nhap san pham 1
        System.out.println("NHAP SAN PHAM 1");
        sp1.nhap();

        // Nhap san pham 2
        System.out.println("\nNHAP SAN PHAM 2");
        sp2.nhap();

        // Xuat san pham 1
        System.out.println("\nTHONG TIN SAN PHAM 1");
        sp1.xuat();

        // Xuat san pham 2
        System.out.println("\nTHONG TIN SAN PHAM 2");
        sp2.xuat();
    }
}

    
}

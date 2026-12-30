package Phần1;
import java.util.Scanner;
public class Bai6 {

class SanPham {
    String tenSp;
    double donGia;
    double giamGia;

    // Tinh thue nhap khau
    public double getThueNhapKhau() {
        return donGia * 0.1;
    }

    // Nhap thong tin san pham
    public void nhap() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap ten san pham: ");
        tenSp = sc.nextLine();

        System.out.print("Nhap don gia: ");
        donGia = sc.nextDouble();

        System.out.print("Nhap giam gia: ");
        giamGia = sc.nextDouble();
    }

    // Xuat thong tin san pham
    public void xuat() {
        System.out.println("Ten san pham: " + tenSp);
        System.out.println("Don gia: " + donGia);
        System.out.println("Giam gia: " + giamGia);
        System.out.println("Thue nhap khau: " + getThueNhapKhau());
    }
}

public class Main {
    public static void main(String[] args) {
        SanPham sp = new SanPham();

        sp.nhap();
        sp.xuat();
    }
}

    
}

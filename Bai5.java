package Phần1;
import java.util.Scanner;
public class Bai5 {

class HCN {
    int dai, rong;

    // Constructor không tham số
    public HCN() {
        dai = 0;
        rong = 0;
    }

    // Constructor có tham số
    public HCN(int dai, int rong) {
        this.dai = dai;
        this.rong = rong;
    }

    // Phương thức nhập
    public void nhap_hcn() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap chieu dai: ");
        dai = sc.nextInt();

        System.out.print("Nhap chieu rong: ");
        rong = sc.nextInt();
    }

    // Phương thức tính diện tích
    public int dien_tich() {
        return dai * rong;
    }

    // Phương thức kiểm tra hình vuông
    public void isSquare() {
        if (dai == rong) {
            System.out.println("Ban vua nhap Hinh Vuong");
        } else {
            System.out.println("Ban vua nhap Hinh Chu Nhat");
        }
    }
}

public class Main {
    public static void main(String[] args) {
        HCN hcn = new HCN();

        hcn.nhap_hcn();

        System.out.println("Dien tich HCN: " + hcn.dien_tich());

        hcn.isSquare();
    }
}

    
}

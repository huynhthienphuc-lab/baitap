package Phần1;
import java.util.Scanner;
public class Bai3 {

class PhepTinh {
    int x, y;

    // Constructor không tham số
    public PhepTinh() {
        x = 0;
        y = 0;
    }

    // Constructor có tham số
    public PhepTinh(int x, int y) {
        this.x = x;
        this.y = y;
    }

    // Phương thức tính tổng
    public int tinhTong() {
        return x + y;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        PhepTinh pt = new PhepTinh();

        System.out.print("Nhap x: ");
        pt.x = sc.nextInt();

        System.out.print("Nhap y: ");
        pt.y = sc.nextInt();

        System.out.println("Tong hai so la: " + pt.tinhTong());
    }
}

}

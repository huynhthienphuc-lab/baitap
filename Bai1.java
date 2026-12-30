package Phần1;

public class Bai1 {
    public class Point {

    // Khai bao thuoc tinh
    int x;
    int y;

    // Constructor
    public Point() {
        this.x = 0;
        this.y = 0;
    }

    // Khoi gan
    public void khoi_gan(int a, int b) {
        this.x = a;
        this.y = b;
    }

    // Di chuyen
    public void di_chuyen(int dx, int dy) {
        this.x += dx;
        this.y += dy;
    }

    // Hien thi
    public void hien_thi() {
        System.out.println("Toa do: ");
        System.out.println("(x, y) = (" + x + ", " + y + ")");
    }

    // Ham main
    public static void main(String[] args) {

        Point p1 = new Point();

        // Hien thi toa do ban dau
        p1.hien_thi();

        // Khoi gan gia tri
        p1.khoi_gan(3, 5);
        p1.hien_thi();

        // Di chuyen
        p1.di_chuyen(2, 5);
        p1.hien_thi();

        System.out.println("\n");
    }
}
}

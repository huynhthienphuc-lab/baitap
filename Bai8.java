package Phần1;

public class Bai8 {
    class SanPham {
    private String tenSp;
    private double donGia;
    private double giamGia;

    // Hàm tạo gồm 3 tham số
    public SanPham(String tenSp, double donGia, double giamGia) {
        this.tenSp = tenSp;
        this.donGia = donGia;
        this.giamGia = giamGia;
    }

    // Hàm tạo gồm 2 tham số
    public SanPham(String tenSp, double donGia) {
        this(tenSp, donGia, 0);
    }

    // Phương thức xuất thông tin
    public void xuat() {
        System.out.println("Ten san pham: " + tenSp);
        System.out.println("Don gia: " + donGia);
        System.out.println("Giam gia: " + giamGia);
        System.out.println("Thue thu nhap: " + getThueThuNhap());
        System.out.println("----------------------");
    }

    // Phương thức tính thuế
    private double getThueThuNhap() {
        return donGia * 0.1;
    }
}

public class Main {
    public static void main(String[] args) {

        // Sản phẩm có giảm giá
        SanPham sp1 = new SanPham("Laptop Acer", 15000000, 1000000);

        // Sản phẩm không giảm giá
        SanPham sp2 = new SanPham("Chuot Gaming", 500000);

        // Xuất thông tin
        System.out.println("SAN PHAM 1:");
        sp1.xuat();

        System.out.println("SAN PHAM 2:");
        sp2.xuat();
    }
}
    
}

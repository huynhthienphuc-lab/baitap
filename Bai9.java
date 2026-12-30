package Phần1;

public class Bai9 {
    class SanPham {
    // Khai báo các thuộc tính private
    private String tenSp;
    private double donGia;
    private double giamGia;

    // Hàm tạo 3 tham số
    public SanPham(String tenSp, double donGia, double giamGia) {
        this.tenSp = tenSp;
        this.donGia = donGia;
        this.giamGia = giamGia;
    }

    // Hàm tạo 2 tham số
    public SanPham(String tenSp, double donGia) {
        this(tenSp, donGia, 0);
    }

    // Getter: Lấy tên sản phẩm
    public String getTenSp() {
        return this.tenSp;
    }

    // Setter: Gán tên sản phẩm
    public void setTenSp(String tenSp) {
        this.tenSp = tenSp;
    }

    // Getter: Lấy đơn giá
    public double getDonGia() {
        return this.donGia;
    }

    // Setter: Gán đơn giá
    public void setDonGia(double donGia) {
        this.donGia = donGia;
    }

    // Getter: Lấy giảm giá
    public double getGiamGia() {
        return this.giamGia;
    }

    // Setter: Gán giảm giá
    public void setGiamGia(double giamGia) {
        this.giamGia = giamGia;
    }

    // Tính thuế thu nhập
    private double getThueThuNhap() {
        return donGia * 0.1;
    }

    // Xuất thông tin sản phẩm
    public void xuat() {
        System.out.println("Ten san pham: " + getTenSp());
        System.out.println("Don gia: " + getDonGia());
        System.out.println("Giam gia: " + getGiamGia());
        System.out.println("Thue thu nhap: " + getThueThuNhap());
    }
}

public class Main {
    public static void main(String[] args) {

        // Tạo sản phẩm thứ nhất
        SanPham sp1 = new SanPham("Laptop Acer", 15000000, 1000000);

        // Tạo sản phẩm thứ hai
        SanPham sp2 = new SanPham("Chuot Gaming", 500000);

        // Xuất thông tin
        System.out.println("SAN PHAM 1:");
        sp1.xuat();

        System.out.println("-------------------");

        System.out.println("SAN PHAM 2:");
        sp2.xuat();

        // Thay đổi thông tin bằng Setter
        sp1.setTenSp("Laptop Dell");
        sp1.setDonGia(18000000);

        // Lấy thông tin bằng Getter
        System.out.println("-------------------");
        System.out.println("TEN SAN PHAM MOI: " + sp1.getTenSp());
        System.out.println("DON GIA MOI: " + sp1.getDonGia());
    }
}

    
}

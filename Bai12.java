package Phần1;

public class Bai12 {
    class HinhChuNhat {
    private double chieuDai;
    private double chieuRong;

    // Hàm khởi tạo mặc định
    public HinhChuNhat() {
        this.chieuDai = 1.0;
        this.chieuRong = 1.0;
    }

    // Hàm khởi tạo 2 tham số
    public HinhChuNhat(double chieuDai, double chieuRong) {
        setChieuDai(chieuDai);
        setChieuRong(chieuRong);
    }

    // Getter và Setter chiều dài
    public double getChieuDai() {
        return chieuDai;
    }

    public void setChieuDai(double chieuDai) {
        if (chieuDai > 0) {
            this.chieuDai = chieuDai;
        } else {
            System.out.println("Chieu dai phai lon hon 0!");
        }
    }

    // Getter và Setter chiều rộng
    public double getChieuRong() {
        return chieuRong;
    }

    public void setChieuRong(double chieuRong) {
        if (chieuRong > 0) {
            this.chieuRong = chieuRong;
        } else {
            System.out.println("Chieu rong phai lon hon 0!");
        }
    }

    // Tính chu vi
    public double tinhChuVi() {
        return (chieuDai + chieuRong) * 2;
    }

    // Tính diện tích
    public double tinhDienTich() {
        return chieuDai * chieuRong;
    }

    // Kiểm tra hình vuông
    public boolean kiemTraHinhVuong() {
        return chieuDai == chieuRong;
    }

    // Hiển thị thông tin
    public void hienThiThongTin() {
        System.out.println("Chieu dai: " + chieuDai);
        System.out.println("Chieu rong: " + chieuRong);
        System.out.println("Chu vi: " + tinhChuVi());
        System.out.println("Dien tich: " + tinhDienTich());

        if (kiemTraHinhVuong()) {
            System.out.println("Day la hinh vuong");
        } else {
            System.out.println("Day la hinh chu nhat");
        }
    }
}

public class Main {
    public static void main(String[] args) {

        // Tạo hình chữ nhật
        HinhChuNhat hcn = new HinhChuNhat(10, 5);

        // Hiển thị thông tin
        hcn.hienThiThongTin();

        System.out.println("------------------");

        // Tạo hình vuông
        HinhChuNhat hv = new HinhChuNhat(5, 5);

        hv.hienThiThongTin();
    }
}

    
}

package Phần1;

public class Bai11 {
    class SanPham {
    private String maSanPham;
    private String tenSanPham;
    private double donGia;
    private int soLuongTonKho;

    // Hàm khởi tạo
    public SanPham(String maSanPham, String tenSanPham,
                   double donGia, int soLuongTonKho) {
        this.maSanPham = maSanPham;
        this.tenSanPham = tenSanPham;
        setDonGia(donGia);
        setSoLuongTonKho(soLuongTonKho);
    }

    // Getter và Setter
    public String getMaSanPham() {
        return maSanPham;
    }

    public void setMaSanPham(String maSanPham) {
        this.maSanPham = maSanPham;
    }

    public String getTenSanPham() {
        return tenSanPham;
    }

    public void setTenSanPham(String tenSanPham) {
        this.tenSanPham = tenSanPham;
    }

    public double getDonGia() {
        return donGia;
    }

    public void setDonGia(double donGia) {
        if (donGia > 0) {
            this.donGia = donGia;
        } else {
            System.out.println("Don gia phai lon hon 0!");
        }
    }

    public int getSoLuongTonKho() {
        return soLuongTonKho;
    }

    public void setSoLuongTonKho(int soLuongTonKho) {
        if (soLuongTonKho >= 0) {
            this.soLuongTonKho = soLuongTonKho;
        } else {
            System.out.println("So luong khong hop le!");
        }
    }

    // Tính tổng giá trị tồn kho
    public double tinhTongGiaTriTonKho() {
        return donGia * soLuongTonKho;
    }

    // Phương thức bán hàng
    public void banHang(int soLuongBan) {
        if (soLuongBan > 0 && soLuongBan <= soLuongTonKho) {
            soLuongTonKho -= soLuongBan;
            System.out.println("Ban hang thanh cong!");
        } else {
            System.out.println("Het hang hoac so luong khong hop le!");
        }
    }

    // Hiển thị thông tin
    public void hienThiThongTin() {
        System.out.println("Ma san pham: " + maSanPham);
        System.out.println("Ten san pham: " + tenSanPham);
        System.out.println("Don gia: " + donGia);
        System.out.println("So luong ton kho: " + soLuongTonKho);
        System.out.println("Tong gia tri ton kho: "
                + tinhTongGiaTriTonKho());
    }
}

public class Main {
    public static void main(String[] args) {
        SanPham sp = new SanPham(
            "SP01", "Laptop Acer", 15000000, 10
        );

        System.out.println("THONG TIN SAN PHAM:");
        sp.hienThiThongTin();

        System.out.println("------------------");

        sp.banHang(3);

        System.out.println("SAU KHI BAN:");
        sp.hienThiThongTin();
    }
}

    
}

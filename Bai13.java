package Phần1;

public class Bai13 {
    class NhanVien {
    // Khai bao thuoc tinh private
    private String maNhanVien;
    private String hoTen;
    private double luongCoBan;
    private int soNgayCong;

    // Ham khoi tao
    public NhanVien(String maNhanVien, String hoTen,
                    double luongCoBan, int soNgayCong) {
        this.maNhanVien = maNhanVien;
        this.hoTen = hoTen;
        setLuongCoBan(luongCoBan);
        setSoNgayCong(soNgayCong);
    }

    // Getter va Setter ma nhan vien
    public String getMaNhanVien() {
        return maNhanVien;
    }

    public void setMaNhanVien(String maNhanVien) {
        this.maNhanVien = maNhanVien;
    }

    // Getter va Setter ho ten
    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    // Getter va Setter luong co ban
    public double getLuongCoBan() {
        return luongCoBan;
    }

    public void setLuongCoBan(double luongCoBan) {
        if (luongCoBan > 0) {
            this.luongCoBan = luongCoBan;
        } else {
            System.out.println("Luong co ban phai lon hon 0!");
        }
    }

    // Getter va Setter so ngay cong
    public int getSoNgayCong() {
        return soNgayCong;
    }

    public void setSoNgayCong(int soNgayCong) {
        if (soNgayCong >= 0 && soNgayCong <= 31) {
            this.soNgayCong = soNgayCong;
        } else {
            System.out.println("So ngay cong phai tu 0 den 31!");
        }
    }

    // Tinh luong thuc linh
    public double tinhLuongThucLinh() {
        return luongCoBan * soNgayCong / 26;
    }

    // Hien thi thong tin nhan vien
    public void hienThi() {
        System.out.println("Ma nhan vien: " + maNhanVien);
        System.out.println("Ho ten: " + hoTen);
        System.out.println("Luong co ban: " + luongCoBan);
        System.out.println("So ngay cong: " + soNgayCong);
        System.out.println("Luong thuc linh: "
                + tinhLuongThucLinh());
    }
}

public class Main {
    public static void main(String[] args) {

        // Tao nhan vien
        NhanVien nv = new NhanVien(
            "NV01",
            "Nguyen Van An",
            10000000,
            26
        );

        // Hien thi thong tin
        System.out.println("THONG TIN NHAN VIEN");
        System.out.println("----------------------");

        nv.hienThi();
    }
}

    
}

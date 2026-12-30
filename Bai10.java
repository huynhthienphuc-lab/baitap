package Phần1;

public class Bai10 {
    class SinhVien {
    private String maSinhVien;
    private String hoTen;
    private int tuoi;
    private double diemTrungBinh;

    // Hàm khởi tạo không tham số
    public SinhVien() {
        this.maSinhVien = "";
        this.hoTen = "";
        this.tuoi = 18;
        this.diemTrungBinh = 0.0;
    }

    // Hàm khởi tạo đầy đủ tham số
    public SinhVien(String maSinhVien, String hoTen,
                    int tuoi, double diemTrungBinh) {
        this.maSinhVien = maSinhVien;
        this.hoTen = hoTen;
        setTuoi(tuoi);
        setDiemTrungBinh(diemTrungBinh);
    }

    // Getter và Setter
    public String getMaSinhVien() {
        return maSinhVien;
    }

    public void setMaSinhVien(String maSinhVien) {
        this.maSinhVien = maSinhVien;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public int getTuoi() {
        return tuoi;
    }

    public void setTuoi(int tuoi) {
        if (tuoi >= 18 && tuoi <= 100) {
            this.tuoi = tuoi;
        } else {
            System.out.println("Tuoi khong hop le!");
        }
    }

    public double getDiemTrungBinh() {
        return diemTrungBinh;
    }

    public void setDiemTrungBinh(double diemTrungBinh) {
        if (diemTrungBinh >= 0 && diemTrungBinh <= 10) {
            this.diemTrungBinh = diemTrungBinh;
        } else {
            System.out.println("Diem khong hop le!");
        }
    }

    // Xếp loại học lực
    public String xepLoaiHocLuc() {
        if (diemTrungBinh >= 8) {
            return "Gioi";
        } else if (diemTrungBinh >= 6.5) {
            return "Kha";
        } else if (diemTrungBinh >= 5) {
            return "Trung binh";
        } else {
            return "Yeu";
        }
    }

    // Hiển thị thông tin
    public void hienThiThongTin() {
        System.out.println("Ma sinh vien: " + maSinhVien);
        System.out.println("Ho ten: " + hoTen);
        System.out.println("Tuoi: " + tuoi);
        System.out.println("Diem trung binh: " + diemTrungBinh);
        System.out.println("Xep loai: " + xepLoaiHocLuc());
    }
}

public class Main {
    public static void main(String[] args) {
        SinhVien sv = new SinhVien(
            "SV01", "Nguyen Van An", 20, 8.5
        );

        sv.hienThiThongTin();
    }
}

    
}

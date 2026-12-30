package Phần1;
import java.util.Scanner;
public class Bai4 {

class Student {
    String ten;
    double diemToan, diemHoa;

    // Constructor không tham số
    public Student() {
        ten = "";
        diemToan = 0;
        diemHoa = 0;
    }

    // Constructor có tham số
    public Student(String ten, double diemToan, double diemHoa) {
        this.ten = ten;
        this.diemToan = diemToan;
        this.diemHoa = diemHoa;
    }

    // Phương thức tính điểm trung bình
    public double tinhDiemTB() {
        return (diemToan + diemHoa) / 2;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Student st = new Student();

        System.out.print("Nhap ten: ");
        st.ten = sc.nextLine();

        System.out.print("Nhap diem Toan: ");
        st.diemToan = sc.nextDouble();

        System.out.print("Nhap diem Hoa: ");
        st.diemHoa = sc.nextDouble();

        System.out.println("Ten sinh vien: " + st.ten);
        System.out.println("Diem trung binh: " + st.tinhDiemTB());
    }
}

    
}

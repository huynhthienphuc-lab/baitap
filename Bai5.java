package Phần2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Bai5 {

    static ArrayList<String> list = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    // 1. Nhap danh sach ho va ten
    public static void nhap() {
        System.out.print("Nhap so luong ho ten: ");
        int n = Integer.parseInt(sc.nextLine());

        for (int i = 0; i < n; i++) {
            System.out.print("Nhap ho ten thu " + (i + 1) + ": ");
            String ten = sc.nextLine();
            list.add(ten);
        }
    }

    // 2. Xuat danh sach
    public static void xuat() {
        if (list.isEmpty()) {
            System.out.println("Danh sach rong!");
            return;
        }

        System.out.println("\nDanh sach ho ten:");
        for (String ten : list) {
            System.out.println(ten);
        }
    }

    // 3. Sap xep giam dan
    public static void sapxep() {
        Collections.sort(list);
        Collections.reverse(list);

        System.out.println("Da sap xep giam dan!");
        xuat();
    }

    // 4. Xuat danh sach ngau nhien
    public static void ngaunhien() {
        Collections.shuffle(list);

        System.out.println("Danh sach ngau nhien:");
        xuat();
    }

    // 5. Tim va xoa ho ten
    public static void xoa() {
        System.out.print("Nhap ho ten can xoa: ");
        String ten = sc.nextLine();

        boolean found = false;

        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).equalsIgnoreCase(ten)) {
                list.remove(i);
                found = true;
                break;
            }
        }

        if (found) {
            System.out.println("Da xoa thanh cong!");
        } else {
            System.out.println("Khong tim thay ho ten!");
        }
    }

    // Menu
    public static void menu() {
        int chon;

        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Nhap danh sach ho va ten");
            System.out.println("2. Xuat danh sach vua nhap");
            System.out.println("3. Xuat danh sach ngau nhien");
            System.out.println("4. Sap xep giam dan va xuat danh sach");
            System.out.println("5. Tim va xoa ho ten");
            System.out.println("6. Ket thuc");
            System.out.print("Moi ban chon: ");

            chon = Integer.parseInt(sc.nextLine());

            switch (chon) {
                case 1:
                    nhap();
                    break;

                case 2:
                    xuat();
                    break;

                case 3:
                    ngaunhien();
                    break;

                case 4:
                    sapxep();
                    break;

                case 5:
                    xoa();
                    break;

                case 6:
                    System.out.println("Ket thuc chuong trinh!");
                    break;

                default:
System.out.println("Lua chon khong hop le!");
            }

        } while (chon != 6);
    }

    // Ham main
    public static void main(String[] args) {
        menu();
    }
}

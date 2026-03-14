import java.util.Scanner;

class SinhVien {

    String maSV;
    String hoTen;
    int namSinh;
    double diemTB;

    void nhap() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Mã SV: ");
        maSV = sc.nextLine();

        System.out.print("Họ tên: ");
        hoTen = sc.nextLine();

        System.out.print("Năm sinh: ");
        namSinh = sc.nextInt();

        System.out.print("Điểm TB: ");
        diemTB = sc.nextDouble();
    }

    String xepLoai() {
        if (diemTB >= 8) return "Giỏi";
        else if (diemTB >= 6.5) return "Khá";
        else if (diemTB >= 5) return "Trung bình";
        else return "Yếu";
    }

    void xuat() {
        System.out.println(maSV + " - " + hoTen + " - " + diemTB + " - " + xepLoai());
    }
}

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Nhập số sinh viên: ");
        int n = sc.nextInt();
        sc.nextLine();

        SinhVien[] ds = new SinhVien[n];

        for (int i = 0; i < n; i++) {
            ds[i] = new SinhVien();
            ds[i].nhap();
            sc.nextLine();
        }

        System.out.println("\nDanh sách sinh viên:");
        for (int i = 0; i < n; i++) {
            ds[i].xuat();
        }

        SinhVien max = ds[0];

        for (int i = 1; i < n; i++) {
            if (ds[i].diemTB > max.diemTB) {
                max = ds[i];
            }
        }

        System.out.println("\nSinh viên điểm cao nhất:");
        max.xuat();
    }
}
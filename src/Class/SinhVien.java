package Class;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class SinhVien {

    private String maSV125;
    private String hoTen125;
    private String lop125;
    private Date ngaySinh125;

    public SinhVien() {
    }
    public SinhVien(String maSV125, String hoTen125, String lop125, Date ngaySinh125) {
        this.maSV125 = maSV125;
        this.hoTen125 = hoTen125;
        this.lop125 = lop125;
        this.ngaySinh125 = ngaySinh125;
    }
    public String getMaSV125() {
        return maSV125;
    }
    public void setMaSV125(String maSV125) {
        this.maSV125 = maSV125;
    }
    public String getHoTen125() {
        return hoTen125;
    }
    public void setHoTen125(String hoTen125) {
        this.hoTen125 = hoTen125;
    }
    public String getLop125() {
        return lop125;
    }
    public void setLop125(String lop125) {
        this.lop125 = lop125;
    }
    public Date getNgaySinh125() {
        return ngaySinh125;
    }
    public void setNgaySinh125(Date ngaySinh125) {
        this.ngaySinh125 = ngaySinh125;
    }

    public void nhap(Scanner sc) {
        System.out.print("Nhap ma sinh vien: ");
        maSV125 = sc.nextLine();
        System.out.print("Nhap ho ten sinh vien: ");
        hoTen125 = sc.nextLine();
        System.out.print("Nhap lop sinh vien: ");
        lop125 = sc.nextLine();
        while (true) {
            System.out.print("Nhap ngay sinh sinh vien (dd/MM/yyyy): ");
            try {
                ngaySinh125 = new SimpleDateFormat("dd/MM/yyyy").parse(sc.nextLine());
                break;
            } catch (Exception e) {
                System.out.println("Ngay sinh khong hop le. Vui long nhap lai!");
                continue;
            }
        }
    }
    public void hienThi() {
        System.out.printf("MSV: %s    ", maSV125);
        System.out.printf("Ten: %s    ", hoTen125);
        System.out.printf("Lop: %s    ", lop125);
        System.out.printf("Ngay sinh: %s    ", new SimpleDateFormat("dd/MM/yyyy").format(ngaySinh125));
    }

}

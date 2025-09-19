package Class;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class TheMuon extends SinhVien{

    private int soMuon125;
    private Date ngayMuon125;
    private Date ngayTra125;
    private String soHieu125;

    public TheMuon() {
        super();
    }
    public TheMuon(String maSV125, String hoTen125, String lop125, Date ngaySinh125, int soMuon125, Date ngayMuon125, Date ngayTra125, String soHieu125) {
        super(maSV125, hoTen125, lop125, ngaySinh125);
        this.soMuon125 = soMuon125;
        this.ngayMuon125 = ngayMuon125;
        this.ngayTra125 = ngayTra125;
        this.soHieu125 = soHieu125;
    }
    public int getSoMuon125() {
        return soMuon125;
    }
    public void setSoMuon125(int soMuon125) {
        this.soMuon125 = soMuon125;
    }
    public Date getNgayMuon125() {
        return ngayMuon125;
    }
    public void setNgayMuon125(Date ngayMuon125) {
        this.ngayMuon125 = ngayMuon125;
    }
    public Date getNgayTra125() {
        return ngayTra125;
    }
    public void setNgayTra125(Date ngayTra125) {
        this.ngayTra125 = ngayTra125;
    }
    public String getSoHieu125() {
        return soHieu125;
    }
    public void setSoHieu125(String soHieu125) {
        this.soHieu125 = soHieu125;
    }

    public void nhap(Scanner sc) {
        super.nhap(sc);
        System.out.print("Nhap so muon: ");
        soMuon125 = Integer.parseInt(sc.nextLine());
        while (true) {
            System.out.print("Nhap ngay muon (dd/MM/yyyy): ");
            try {
                ngayMuon125 = new SimpleDateFormat("dd/MM/yyyy").parse(sc.nextLine());
                break;
            } catch (Exception e) {
                System.out.println("Ngay muon khong hop le. Vui long nhap lai!");
            }
        }
        while (true) {
            System.out.print("Nhap ngay tra (dd/MM/yyyy): ");
            try {
                ngayTra125 = new SimpleDateFormat("dd/MM/yyyy").parse(sc.nextLine());
                break;
            } catch (Exception e) {
                System.out.println("Ngay tra khong hop le. Vui long nhap lai!");
            }
        }
        System.out.print("Nhap so hieu: ");
        soHieu125 = sc.nextLine();
    }

    public void hienThi() {
        super.hienThi();
        System.out.printf("So muon: %d    ", soMuon125);
        System.out.printf("Ngay muon: %s    ", new SimpleDateFormat("dd/MM/yyyy").format(ngayMuon125));
        System.out.printf("Ngay tra: %s    ", new SimpleDateFormat("dd/MM/yyyy").format(ngayTra125));
        System.out.printf("So hieu: %s\n", soHieu125);
    }




}

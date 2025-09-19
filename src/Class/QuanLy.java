package Class;
import java.util.ArrayList;
import java.util.Scanner;
public class QuanLy {
    private ArrayList<TheMuon> dsTheMuon125;
    public QuanLy() {
        dsTheMuon125 = new ArrayList<>();
    }
    public ArrayList<TheMuon> getDsTheMuon125() {
        return dsTheMuon125;
    }
    public void setDsTheMuon125(ArrayList<TheMuon> dsTheMuon125) {
        this.dsTheMuon125 = dsTheMuon125;
    }
    public void themTheMuon(TheMuon theMuon) {
        dsTheMuon125.add(theMuon);
    }
    public void nhapDSTheMuon(Scanner sc) {
        int n;
        System.out.print("Nhap so luong the muon: ");
        n = sc.nextInt();
        sc.nextLine();
        for (int i = 0; i < n; i++) {
            System.out.println("Nhap thong tin the muon thu " + (i + 1) + ":");
            TheMuon theMuon = new TheMuon();
            theMuon.nhap(sc);
            themTheMuon(theMuon);
        }
    }
    public void hienThiDSTraCuoiThang() {
        for(TheMuon tm : dsTheMuon125) {
            if(tm.getNgayTra125().getDate() == 31 || tm.getNgayTra125().getDate() == 30) {
                System.out.println("-------------------------------");
                tm.hienThi();
                System.out.println("-------------------------------");
            }
        }
    }
}

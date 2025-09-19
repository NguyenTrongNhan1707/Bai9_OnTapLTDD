package Test;

import java.util.Scanner;

import Class.QuanLy;

public class TestClass {

    public static void main(String[] args) {
        
        QuanLy ql = new QuanLy();
        Scanner sc = new Scanner(System.in);
        ql.nhapDSTheMuon(sc);
        System.out.println("Danh sach tra cuoi thang:");
        ql.hienThiDSTraCuoiThang();
        sc.close();

    }

}

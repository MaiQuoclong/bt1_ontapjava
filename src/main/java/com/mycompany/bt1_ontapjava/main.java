package com.mycompany.bt1_ontapjava;

import java.util.Scanner;

public class main {   
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Nhap 2 phan so
        PhanSo ps1_227 = new PhanSo();
        System.out.println("Nhap phan so thu nhat");
        ps1_227.nhap(sc);

        PhanSo ps2_227 = new PhanSo();
        System.out.println("Nhap phan so thu hai");
        ps2_227.nhap(sc);

        System.out.println("\n===== Ket qua =====");
        System.out.print("Phan so 1: ");
        ps1_227.hienThi();
        System.out.print("Phan so 2: ");
        ps2_227.hienThi();

        // Thuc hien cac phep toan
        PhanSo tong_227 = ps1_227.cong(ps2_227);
        PhanSo hieu_227 = ps1_227.tru(ps2_227);
        PhanSo tich_227 = ps1_227.nhan(ps2_227);
        PhanSo thuong_227 = null;

        System.out.print("Tong: ");
        tong_227.hienThi();

        System.out.print("Hieu: ");
        hieu_227.hienThi();

        System.out.print("Tich: ");
        tich_227.hienThi();

        try {
            thuong_227 = ps1_227.chia(ps2_227);
            System.out.print("Thuong: ");
            thuong_227.hienThi();
        } catch (Exception e) {
            System.out.println("Thuong: loi - " + e.getMessage());
        }
    }
}

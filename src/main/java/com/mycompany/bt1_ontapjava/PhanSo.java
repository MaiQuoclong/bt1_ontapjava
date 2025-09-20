package com.mycompany.bt1_ontapjava;

import java.util.Scanner;

public class PhanSo {
    private int tuSo;
    private int mauSo;

    // Constructor mac dinh
    public PhanSo() {
        tuSo = 0;
        mauSo = 1;
    }

    // Constructor co tham so
    public PhanSo(int tuSo, int mauSo) {
        this.tuSo = tuSo;
        if (mauSo == 0) {
            System.out.println("Mau so phai khac 0");
            this.mauSo = 1;
        } else {
            this.mauSo = mauSo;
        }
        rutGon();
    }

    // Ham nhap phan so
    public void nhap(Scanner sc) {
        System.out.print("Nhap tu so: ");
        tuSo = sc.nextInt();
        System.out.print("Nhap mau so: ");
        mauSo = sc.nextInt();
        if (mauSo == 0) {
            System.out.println("Mau so khac 0");
            mauSo = 1;
        }
        rutGon();
    }

    // Hien thi
    public void hienThi() {
        System.out.println(tuSo + "/" + mauSo);
    }

    // Rut gon
    public void rutGon() {
        int gcd = UCLN(Math.abs(tuSo), Math.abs(mauSo));
        if (gcd != 0) {
            tuSo /= gcd;
            mauSo /= gcd;
        }
        if (mauSo < 0) { // Dua dau am len tu so
            tuSo = -tuSo;
            mauSo = -mauSo;
        }
    }

    // UCLN
    private int UCLN(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a == 0 ? 1 : a;
    }

    // Cac phep toan
    public PhanSo cong(PhanSo ps) {
        return new PhanSo(this.tuSo * ps.mauSo + ps.tuSo * this.mauSo,
                          this.mauSo * ps.mauSo);
    }

    public PhanSo tru(PhanSo ps) {
        return new PhanSo(this.tuSo * ps.mauSo - ps.tuSo * this.mauSo,
                          this.mauSo * ps.mauSo);
    }

    public PhanSo nhan(PhanSo ps) {
        return new PhanSo(this.tuSo * ps.tuSo,
                          this.mauSo * ps.mauSo);
    }

    public PhanSo chia(PhanSo ps) {
        if (ps.tuSo == 0) {
            throw new IllegalArgumentException("Khong duoc chia phan so co tu so bang 0");
        }
        return new PhanSo(this.tuSo * ps.mauSo,
                          this.mauSo * ps.tuSo);
    }
}

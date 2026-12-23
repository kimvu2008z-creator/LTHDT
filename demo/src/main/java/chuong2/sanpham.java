package chuong2;

import java.util.Scanner;

public class sanpham {
    private String tensp;
    private double dongia, giamgia, thueNhapKhau;

    Scanner cs = new Scanner(System.in);

    public sanpham(String tensp, double dongia, double giamgia) {
        this.tensp = tensp;
        this.dongia = dongia;
        this.giamgia = giamgia;
    }

    public void setTensp(String tensp) {
        this.tensp = tensp;
    }

    public void setDongia(double dongia) {
        this.dongia = dongia;
    }

    public void setGiamgia(double giamgia) {
        this.giamgia = giamgia;
        if (giamgia > dongia) {
            System.out.println("giam gia khong duoc lon hon don gia");
        } else {
            this.giamgia = giamgia;
        }
    }

    public String getTensp() {
        return tensp;
    }

    public double getDongia() {
        return dongia;
    }

    public double getGiamgia() {
        return giamgia;
    }

    void nhap() {
        System.out.println("moi ban nhap ten san pham : ");
        tensp = cs.nextLine();
        System.out.println("moi ban nhap don gia : ");
        dongia = cs.nextDouble();
        System.out.println("moi ban nhap giam gia : ");
        giamgia = cs.nextDouble();
    }

    private double getThueNhapKhau() {
        return dongia * 0.1;
    }

    void xuat() {
        System.out.println("ten san pham : " + tensp);
        System.out.println("don gia : " + dongia);
        System.out.println("giam gia : " + giamgia);
        System.out.println("thue nhap khau : " + getThueNhapKhau());
    }

    public static void main(String[] args) {
        sanpham sp = new sanpham(" ", 0, 0);
        sp.nhap();
        sp.xuat();
    }
}

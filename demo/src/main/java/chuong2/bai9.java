package chuong2;

import java.util.Scanner;

public class bai9 {
    static class sanpham {
        private String sanpham;
        private double dongia, giamgia;
        Scanner sc = new Scanner(System.in);
        public sanpham(String sanpham, double dongia, double giamgia) {
            this.sanpham = sanpham;
            this.dongia = dongia;
            this.giamgia = giamgia;
        }
        public sanpham() {
        }
        public String getSanpham() {
            return sanpham;
        }
        public void setSanpham(String sanpham) {
            this.sanpham = sanpham;
        }
        public double getDongia() {
            return dongia;
        }
        public void setDongia(double dongia) {
            this.dongia = dongia;
        }
        public double getGiamgia() {
            return giamgia;
        }
        public void setGiamgia(double giamgia) {
            this.giamgia = giamgia;
        }
        void nhap() {
             
            System.out.println("moi ban nhap ten san pham : ");
            sanpham = sc.nextLine();
            System.out.println("moi ban nhap don gia : ");
            dongia = sc.nextDouble();
            System.out.println("moi ban nhap giam gia : ");
            giamgia = sc.nextDouble();
        }
        void xuat() {
            System.out.println("________________________________________________________________________");
            System.out.println("ten san pham : " +getSanpham());
            System.out.println("don gia : " + getDongia());
            System.out.println("giam gia : " + getGiamgia());
            System.out.println("________________________________________________________________________");
        }
        public static void main(String[] args) {
            sanpham sp1 = new sanpham();
            sanpham sp2 = new sanpham();
            sp1.nhap();
            sp2.nhap();
            System.out.println("Thong tin san pham 1 : ");
            sp1.xuat();
            System.out.println("Thong tin san pham 2 : ");
            sp2.xuat();
        }
    }
   
}

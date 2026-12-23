package chuong2;

import java.util.Scanner;

public class bai8 {
    static class sanpham {
        private String tensp;
        private double dongia, giamgia;
        Scanner sc = new Scanner(System.in);

        public sanpham(String tensp, double dongia, double giamgia) {
            this.tensp = tensp;
            this.dongia = dongia;
            this.giamgia = giamgia;
        }
        public sanpham() {
        }

        public sanpham(String tensp, double dongia) {
            this(tensp, dongia, 0);
        }

        private double getThueNhapKhau() {
            return dongia * 0.1;
        }

        void nhap() {
            System.out.println("moi ban nhap ten san pham : ");
            tensp = sc.nextLine();
            System.out.println("moi ban nhap don gia : ");
            dongia = sc.nextDouble();
            System.out.println("moi ban nhap giam gia : ");
            giamgia = sc.nextDouble();
        }

        void xuat() {
             System.out.println("+++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++");
            System.out.println("ten san pham : " + tensp);
            System.out.println("don gia : " + dongia);
            System.out.println("giam gia : " + giamgia);
            System.out.println("thue nhap khau : " + getThueNhapKhau());
            System.out.println("++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++");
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

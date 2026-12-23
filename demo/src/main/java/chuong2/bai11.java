package chuong2;

import java.util.Scanner;

public class bai11 {
    static class sanpham {
        private String maSp, tenSp;
        private double donGia;
        private int Sltonkho;
        Scanner sc = new Scanner(System.in);

        public sanpham() {
        }

        public sanpham(String maSp, String tenSp, Double donGia, int Sltonkho) {
            this.tenSp = tenSp;
            this.maSp = maSp;
            this.donGia = donGia;
            this.Sltonkho = Sltonkho;

        }

        public String getMaSp() {
            return maSp;
        }

        public void setMaSp(String maSp) {
            this.maSp = maSp;
        }

        public String getTenSp() {
            return tenSp;
        }

        public void setTenSp(String tenSp) {
            this.tenSp = tenSp;
        }

        public double getDonGia() {

            return donGia;
        }

        public void setDonGia(double donGia) {

            while (donGia < 0) {
                System.out.println("don gia khong nho hon 0");
                System.out.println("vui long nhap lai don gia :");
                donGia = sc.nextDouble();
            }
            this.donGia = donGia;

        }

        public int getSltonkho() {
            return Sltonkho;
        }

        public int setSltonkho(int sltonkho) {
            while (sltonkho < 0) {
                System.out.println("so luong ton kho khong nho hon 0 ");
                System.out.println("vui long nhap lai");
                sltonkho = sc.nextInt();
            }
            this.Sltonkho = sltonkho;

            return Sltonkho;

        }

        double tonghangtongkho() {
            return donGia * Sltonkho;
        }

        void nhap() {
            System.out.println("nhap ten san pham");
            tenSp = sc.nextLine();
            System.out.println("nhap ma san pham");
            maSp = sc.nextLine();
            System.out.println("nhap don gia");
            donGia = sc.nextDouble();
            setDonGia(donGia);
            System.out.println("nhap so luong ton kho : ");
            Sltonkho = sc.nextInt();
            setSltonkho(Sltonkho);
        }

        void xuat() {
            System.out.println("_____________________________");
            System.out.println("ten san pham : " + tenSp);
            System.out.println("ma san pham :" + maSp);
            System.out.println("don gia san pham : " + getDonGia());
            System.out.println("so luong ton kho la : " + getSltonkho());
            System.out.println("tong so luong hang ton kho la :" + tonghangtongkho());
            System.out.println("______________________________");

        }

        public static void main(String[] args) {
            sanpham sp1 = new sanpham();
            sp1.nhap();
            sp1.xuat();

        }

    }

}

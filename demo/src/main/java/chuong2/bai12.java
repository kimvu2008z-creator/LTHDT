package chuong2;

import java.util.Scanner;

public class bai12 {
    static class hcn {
        private double dai, rong;
        Scanner sc = new Scanner(System.in);

        public hcn() {
            this.dai = 1;
            this.rong = 1;
        }

        public hcn(double dai, double rong) {
            this.dai = rong;
            this.rong = rong;
        }

        public double getDai() {
            return dai;
        }

        public void setDai(double dai) {
            while (dai <= 0.1) {
                System.out.println("chieu dai khong duoc nho hon 0.1");
                System.out.println("vui long nhap lai : ");
                dai = sc.nextDouble();
            }
            this.dai = dai;
        }

        public double getRong() {
            return rong;
        }

        public void setRong(double rong) {
            while (rong <= 0.1) {
                System.out.println("chiau dai khong duoc be hon 0.1");
                System.out.println("vui long nhap lai : ");
                rong = sc.nextDouble();
            }
            this.rong = rong;
        }

        double chuvihcn() {
            return (dai + rong) * 2;

        }

        double dienthichhcn() {
            return dai * rong;
        }

        boolean kiemtra() {
            if (dai == rong) {
                return false;
            }else{
                return true;
            }

        }

        void nhap() {
            System.out.println("nhap chieu dai hinh chu nhat : ");
            dai = sc.nextDouble();
            setDai(dai);
            System.out.println("nhap chieu rong hinh chu nhat : ");
            rong = sc.nextDouble();
            setRong(rong);

        }

        void xuat() {
            System.out.println("______________________________");
            System.out.println("chu vi hinh chu nhat la : " + chuvihcn());
            System.out.println("dien tich hinh chu nhat la : " + dienthichhcn());
            if (kiemtra()==false) {
                System.out.println("day la hinh vuong");
                
            } else {
                System.out.println("day la hinh chu nhat");
               
            }
        }
    }
    public static void main(String[] args) {
        hcn h1= new hcn();
        h1.nhap();
        h1.xuat();
    }
}

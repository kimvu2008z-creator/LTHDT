package chuong2;

import java.util.Scanner;

public class bai10 {
    static class sinhvien {
        private String hoTen, maSV;
        private double diemTB;
        private int tuoi;
        Scanner sc = new Scanner(System.in);
        public sinhvien(String hoTen, String maSV, double diemTB, int tuoi) {
            this.hoTen = hoTen;
            this.maSV = maSV;
            this.diemTB = diemTB;
            this.tuoi = tuoi;

        }

        public sinhvien() {

        }

        public String getHoTen() {
            return hoTen;
        }

        public void setHoTen(String hoTen) {
            this.hoTen = hoTen;
        }

        public String getMaSV() {
            return maSV;
        }

        public void setMaSV(String maSV) {
            this.maSV = maSV;
        }

        public double getDiemTB() {
            return diemTB;
        }

        public void setDiemTB(double diemTB) {
            this.diemTB = diemTB;
            if (diemTB < 0 || diemTB > 10) {
                System.out.println("diem trung binh khong hop le");
            } else {
                System.out.println("diem trung binh hop le");
            }
        }

        public int getTuoi() {
            return tuoi;
        }

        public void setTuoi(int tuoi) {
            this.tuoi = tuoi;
            if (tuoi < 18||tuoi>60) {
                System.out.println("ban chua du tuoi de dang ky hoc");
            } else {
                System.out.println("ban da du tuoi de dang ky hoc");
            }
        }
        void nhap() {
            System.out.println("moi ban nhap ho ten sinh vien : ");
            hoTen = sc.nextLine();
            System.out.println("moi ban nhap ma sinh vien : ");
            maSV = sc.nextLine();
            System.out.println("moi ban nhap diem trung binh : ");
            diemTB = sc.nextDouble();
            System.out.println("moi ban nhap tuoi : ");
            tuoi = sc.nextInt();
        }
        void xuat() {
            System.out.println("________________________________________________________________________");
            System.out.println("ho ten sinh vien : " + getHoTen());
            System.out.println("ma sinh vien : " + getMaSV());
            System.out.println("diem trung binh : " + getDiemTB());
            System.out.println("tuoi : " + getTuoi());
            System.out.println("________________________________________________________________________");
        }
        public static void main(String[] args) {
            sinhvien sv1 = new sinhvien();
            sv1.nhap();
            System.out.println("Thong tin sinh vien 1 : ");
            sv1.xuat();
        }
    }
}

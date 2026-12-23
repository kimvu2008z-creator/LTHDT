package chuong2;

import java.util.Scanner;

public class student {

    double x, y;
    String ten;
    Scanner sc = new Scanner(System.in);

    public student() {
        System.out.println("nhap ten hoc sinh : ");
        ten = sc.nextLine();
        System.out.println("nhap diem hoa : ");
        x = sc.nextDouble();
        System.out.println("nhap diem toan");
        y = sc.nextDouble();
    }

    public student(String ten, double x, double y) {
        this.x = x;
        this.y = y;
        this.ten = ten;
    }

    void hien_thi() {
        System.out.println("diem trung binh cua hoc sinh " + ten + " la " + ((x + y) / 2));
    }

    public static void main(String[] args) {
        student st = new student();
        st.hien_thi();

    }

}
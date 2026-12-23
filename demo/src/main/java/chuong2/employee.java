package chuong2;

import java.util.Scanner;

public class employee {
    long Cccd;
    String hoTen;

    public employee() {
        Scanner sc = new Scanner(System.in);
        System.out.println("moi ban nhap so Cccd : ");
        Cccd = sc.nextLong();
        sc.nextLine();
        System.out.println("moi ban nhap ho va ten : ");
        this.hoTen = sc.nextLine();
      
    }

    public employee(int Cccd, String hoTen) {
        this.Cccd = Cccd;
        this.hoTen = hoTen;}


    void nhap() {
        System.out.println("ho va ten : " + hoTen);
        System.out.println("so Cccd : " + Cccd);
    }

    public static void main(String[] args) {
        employee e2 = new employee();

        e2.nhap();
        }

}

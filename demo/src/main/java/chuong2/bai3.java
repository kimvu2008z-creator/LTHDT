package chuong2;

import java.util.Scanner;

public class bai3 {
    String mauday;
    int szgiay;
    public bai3(){
Scanner sc = new Scanner(System.in);
System.out.println("moi ban nhap size day");
szgiay= sc.nextInt();
sc.nextLine();
System.out.println("moi ban nhap mau giay");
mauday = sc.nextLine();
    }
    void hien_thi(){
        System.out.println("size day cua ban la : "+szgiay);
        System.out.println("mau day cua ban la : "+mauday);
    }

    public static void main(String[] args) {
        bai3 vdt = new bai3();
        vdt.hien_thi();
        //System.out.println("mau day"+vdt.mauday + " size day "+vdt.szgiay);

        
    }
}


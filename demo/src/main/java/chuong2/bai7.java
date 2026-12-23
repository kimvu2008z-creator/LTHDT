package chuong2;

import java.util.Scanner;

public class bai7 {
    static class sanpham{
        String tensp;
        Scanner sc = new Scanner(System.in);
        public sanpham(String tensp){
            this.tensp=tensp;
        }
        void nhap(){
            System.out.println("moi ban nhap ten san pham : ");
            tensp=sc.nextLine();
        }
        void xuat(){
            System.out.println("ten san pham : "+tensp);
        }
        public static void main(String[] args) {
            sanpham sp1 = new sanpham("san pham 1");
            sanpham sp2 = new sanpham("san pham 2");
            sp1.nhap();
            sp2.nhap();
            System.out.println("_____________________________");
            sp1.xuat();   
            sp2.xuat();
        }
        
    }
}

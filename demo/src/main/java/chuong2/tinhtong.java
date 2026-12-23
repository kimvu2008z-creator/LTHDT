package chuong2;

import java.util.Scanner;

public class tinhtong {
    int x, y;
    Scanner sc =new Scanner(System.in);

    public tinhtong() {
        System.out.println("moi ban nhap gia tri x : ");
        x = sc.nextInt();
        System.out.println("moi ban nhap gia tri y : ");
        y = sc.nextInt();
    }

    public tinhtong(int x, int y) {
        this.x = x;
        this.y = y;
    }

    void xuat(){
        System.out.println("ket qua = "+(x+y));
    }
    public static void main(String[] args) {
        tinhtong b1= new tinhtong();
        b1.xuat();
        
    }

}

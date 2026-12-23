package chuong2;

import java.util.Scanner;

public class hcn {
    int dai,rong;
    Scanner sc = new Scanner(System.in);
   
    public hcn(){
        //ko tham so
        this.dai=0;
        this.rong=0;

    }
    public hcn(int dai,int rong){
        this.dai=dai;
        this.rong=rong;
    }
     void nhap(){
        System.out.println("moi ban nhap chieu dai : ");
        this.dai=sc.nextInt();
        System.out.println("moi ban nhap chieu rong : ");
        this.rong=sc.nextInt();
    }
    int dienthich_cn(){
        return this.dai*this.rong;
    
    }
    //ktra hinh vuong hay hinh chu nhat
    void kiemtra(){
        if(this.dai==this.rong){
            System.out.println("day la hinh vuong");
        }
        else{
            System.out.println("day la hinh chu nhat");
        }

    }//ham chay chuong trinh
    public static void main(String[] args) {
        hcn h1 =new hcn();
        h1.nhap();
        h1.kiemtra();
        h1.dienthich_cn();

        System.out.println("dien tich hinh Chu Nhat la : "+ h1.dienthich_cn());
    }

}

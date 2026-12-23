package chuong2;

import java.util.Scanner;

public class bai13 {
    static class qlnv {
    private String maNv,hoten;
    private double luongcb;
    private int ngaycong;
    Scanner sc = new Scanner(System.in);
    public qlnv(){}
    public qlnv(String maNv,String hoten,double luongcb,int ngaycong){
        this.maNv=maNv;
        this.hoten=hoten;
        this.luongcb=luongcb;
        this.ngaycong=ngaycong;
        
    }
    public String getMaNv() {
        return maNv;
    }
    public void setMaNv(String maNv) {
        this.maNv = maNv;
    }
    public String getHoten() {
        return hoten;
    }
    public void setHoten(String hoten) {
        this.hoten = hoten;
    }
    public double getLuongcb() {
        return luongcb;
    }
    public void setLuongcb(double luongcb) {
        while (luongcb<=0) {
            System.out.println("luong co ban phai lon hon 0");
            System.out.println("vui long nhap lai");
            luongcb=sc.nextDouble();
            
        }
        this.luongcb = luongcb;
    }
    public int getNgaycong() {
        return ngaycong;
    }
    public void setNgaycong(int ngaycong) {
        while (ngaycong<=0||ngaycong>31) {
            System.out.println("ngay cong khong be hon 0 va lon hon 31 ");
            System.out.println("vui long nhap lai");
            ngaycong=sc.nextInt();
        }
        this.ngaycong = ngaycong;
    }
    double thuclinh(){
        return (luongcb*ngaycong)/26;
    }
    void nhap(){
        System.out.println("nhap ho ten : ");
        hoten=sc.nextLine();
        System.out.println("nhap ma nv : ");
        maNv=sc.nextLine();
        System.out.println("nhap muc luong co ban : ");
        luongcb=sc.nextDouble();
        setLuongcb(luongcb);
        System.out.println("nhap so ngay cong : ");
        ngaycong =sc.nextInt();
        setNgaycong(ngaycong);
    }
    void xuat(){
        System.out.println("__________________________");
        System.out.println("ho ten : "+hoten);
        System.out.println("ma nv : "+maNv);
        System.out.println("muc luong co ban : "+getLuongcb());
        System.out.println("so ngay cong : "+getNgaycong());
        System.out.println("luong thuc linh la : "+thuclinh());
        System.out.println("_______________________________");
    }
    public static void main(String[] args) {
        qlnv q1 = new qlnv();
        q1.nhap();
        q1.xuat();
    }

    }
    

    
}

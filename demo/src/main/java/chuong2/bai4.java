package chuong2;

public class bai4 {
    int maSv;
    String hoTen;
    public bai4() {
        this.maSv = 256;
        this.hoTen ="Nguyen Kim Vu"; 
    }
    public bai4(int maSv,String hoTen){
        this.maSv=maSv;
        this.hoTen =hoTen;
    }
void hienthi(){
    System.out.println("ma sinh vien :"+maSv);
    System.out.println("ho ten : "+hoTen);
} 
    public static void main(String[] args) {
        bai4 b4 = new bai4();
        b4.maSv = 3668;
        b4.hoTen = "nguyen van a";
        b4 .hienthi();
        bai4 zz = new bai4();
        zz.maSv = 245;
        zz.hoTen = "nguyen van b";
        zz.hienthi();

    }
       
    
        }

        
    
    


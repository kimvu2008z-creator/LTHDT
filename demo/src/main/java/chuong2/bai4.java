package chuong2;

public class bai4 {
    int maSv;
    String hoTen;
    public bai4() {
        this.maSv = 3667;
        this.hoTen ="Nguyen Kim Vu"; 
    }
    public bai4(int maSv,String hoTen){
        this.maSv=maSv;
        this.hoTen =hoTen;
    }
void hienthi(){
    System.out.println("ma sinh vien"+maSv+"hoten"+hoTen);
} 
    public static void main(String[] args) {
        bai4 b4 = new bai4();
        b4 .hienthi();
       
        

        ;

    }
       
    
        }

        
    
    


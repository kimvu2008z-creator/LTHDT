package chuong2;

public class bai5 {
    private String hoTen;
    private double diem;

    public bai5(String hoTen, double diem) {
        this.hoTen = hoTen;
        this.diem = diem;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public String getHoTen() {
        return hoTen;
    }

    public double getDiem() {
        return diem;
    }

    public void setDiem(double diem) {
        this.diem = diem;
        if (diem > 0 || diem <= 10) {
            System.out.println("nhap diem khpong hop le");

        } else {
    
        }

    }

    public static void main(String[] args) {
        bai5 b5 = new bai5("vu", 11);
        b5.setDiem(5);
        System.out.println(b5.getDiem());
    }

}

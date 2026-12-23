package chuong2;

public class point {
    int x, y;

    public point() {
        this.x = 0;
        this.y = 0;
    }

    public point(int a, int b) {
        this.x = a;
        this.y = b;
    }

    public void di_chuyen(int ax, int by) {
        this.x += ax;
        this.y += by;
    }

    void hien_thi() {
        System.out.print("toa do : ");
        System.out.println("(x,y)=(" + x + "," + y + ")");
    }

    public static void main(String[] args) {
        point p1 = new point();
        p1.x = 0;
        p1.y = 3;
        p1.hien_thi();
        point p2 = new point();
        p2.x = 3;
        p2.y = 5;
        p2.hien_thi();
        p1.di_chuyen(2, 5);
        p1.hien_thi();

    }

}

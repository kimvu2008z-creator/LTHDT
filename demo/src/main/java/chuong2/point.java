package chuong2;

public class point {
    double x, y;

    public point() {
        this.x = 0;
        this.y = 0;
    }

    public point(double a, double b) {
        this.x = a;
        this.y = b;
    }

    public void poin(double ax, double by) {
        this.x += ax;
        this.y += by;
    }

    void hien_thi() {
        System.out.println("toa do : ");
        System.out.println("(x,y)=(" + x + "," + y);
    }

    public static void main(String[] args) {
        point p1 = new point();
        p1.x = 0;
        p1.y = 0;
      
    }
}
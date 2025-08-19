package Inheritance;

public class box {
    double l;
    double w;
    double h;

    public box() {
        this.l = -1;
        this.w=-1;
        this.h=-1;
    }

    public box(double l, double w, double h) {
        this.l = l;
        this.w=w;
        this.h=h;
    }
    public box(double side)
    {
        this.l=side;
        this.w=side;
        this.h=side;
    }
}

package Inheritance;

public class boxWeight extends box{
    double weight;

    public boxWeight() {
        this.weight = -1;
    }
    public boxWeight(double weight) {
        this.weight = weight;
    }
    public boxWeight(double l,double w,double h,double weight) {
        super(l,w,h);
        this.weight = weight;
    }
    void display()
    {
        System.out.println(l+" "+w+" "+h+" "+weight);
    }
}

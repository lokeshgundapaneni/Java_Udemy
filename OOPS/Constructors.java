package OOPS;

class construct
{
    private double length;
    private double breadth;
    public construct()
    {
    length=1;
    breadth=1;
    }
    public construct(double l,double b)
    {
        setlength(l);
        setbreadth(b);
    }
    public construct(int s)
    {
        length=breadth=s;
    }
    public void setlength(double l)
    {
        if(l>0)
            length=l;
        else
            length=0;
    }
    public void setbreadth(double b)
    {
        if(b>0)
            breadth=b;
        else
            breadth=0;
    }
    public double getlength()
    {
        return breadth;
    }
    public double getbreadth()
    {
        return length;
    }
    public double Area()
    {
        return getlength()*getbreadth();
    }
    public double perimeter()
    {
        return 2*(getlength()+getbreadth());
    }

}
public class Constructors {
    public static void main(String[] args) {
    construct c=new construct(-1,-5);
    System.out.println("area is : "+c.Area());
    System.out.println("perimeter is : "+c.perimeter());

    }
}

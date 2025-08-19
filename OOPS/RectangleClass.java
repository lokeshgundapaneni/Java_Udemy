package OOPS;

class Rectangle
{
    public double length;
    public double breadth;
    public double area()
    {
        return length*breadth;
    }
    public double perimeter()
    {
        return 2*(length*breadth);
    }
}
public class RectangleClass {
    public static void main(String[] args) {
    Rectangle obj=new Rectangle();
    Rectangle obj1=new Rectangle();
    obj.length=52;
    obj.breadth=10;
    obj1.length=21;
    obj1.breadth=22;
    System.out.println(obj.area());
    System.out.println(obj.perimeter());
    System.out.println();
    System.out.println(obj1.area());
    System.out.println(obj1.perimeter());
    }
}

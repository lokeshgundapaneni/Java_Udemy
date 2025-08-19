package Inheritance;

class circle
{
    public double radius;
    public double area()
    {
        return 2*Math.PI*radius*radius;
    }
    public double perimeter()
    {
        return 2*Math.PI*radius;
    }
}
class cylinder extends circle
{
    public double height;
    public double volume()
    {
        return Math.PI*radius*radius*height;
    }
}
public class Example1 {
    public static void main(String[] args)
    {
        cylinder obj=new cylinder();
        obj.radius=50;
        obj.height=100;
        System.out.println(obj.area());
        System.out.println(obj.perimeter());
        System.out.println(obj.volume());

    }
}

package OOPS;

class circle
{
    public double radius;
    public double area()
    {
        return Math.PI*radius*radius;
    }
    public double perimeter()
    {
        return 2*Math.PI*radius;
    }
    public double circumference()
    {
        return perimeter();
    }
}
public class CircleClass {
    public static void main(String[] args) {
        circle obj=new circle();
        circle obj1=new circle();
        obj.radius=5;
        obj1.radius=10;
        System.out.println(obj.area());
        System.out.println(obj.perimeter());
        System.out.println(obj.circumference());
        System.out.println();
        System.out.println(obj1.area());
        System.out.println(obj1.perimeter());
        System.out.println(obj1.circumference());
    }
}

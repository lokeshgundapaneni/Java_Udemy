package OOPS;

class cylinder
{
    private double radius;
    private double height;
    //get dimentions
    public double getRadius()
    {
        return radius;
    }
    public double getHeight()
    {
        return height;
    }
    //setting dimentions
    public void setRadius(double r)
    {
        if(r>0)
            radius=r;
        else
            radius=0;
    }
    public void setHeight(double h)
    {
        if(h>0)
            height=h;
        else
            height=0;
    }
    public void setdimentions(double r,double h)
    {
        if (r>0 && h>0) {
            radius = r;
            height=h;
        }
        else {
            radius = 0;
            height = 0;
        }
    }
    //constructors
    public cylinder()
    {
        radius=0;
        height=0;
    }
    public cylinder(double r)
    {
        setRadius(r);
        setHeight(0);
    }
    public cylinder(double r,double h)
    {
        setRadius(r);
        setHeight(h);
    }
    public double getSurfaceArea() {
        return 2 * Math.PI * radius * (radius + height);
    }
    public double getLateralSurfaceArea() {
        return 2 * Math.PI * radius * height;
    }
    public double getVolume() {
        return Math.PI * Math.pow(radius, 2) * height;
    }
}
public class cylinders {
    public static void main(String[] args) {
    cylinder c=new cylinder(10);
    System.out.println("surface area is : "+c.getSurfaceArea());
    System.out.println("lateral surface area is : "+c.getLateralSurfaceArea());
    System.out.println("volume is : "+c.getVolume());
    }
}

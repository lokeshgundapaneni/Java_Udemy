package Inheritance;
class rectangle
{
    public int length;
    public int breadth;
    rectangle()
    {
        length=breadth=1;
    }
    rectangle(int l)
    {
        length=l;
        breadth=1;
    }
    rectangle(int l,int b)
    {
        length=l;
        breadth=b;
    }
}
class cuboid extends rectangle
{
    public int height;
    cuboid()
    {
        height=1;
    }
    cuboid(int h)
    {
        height=h;
    }
    cuboid(int l,int b)
    {
        super(l,b);
        height=1;
    }
    cuboid(int l,int b,int h)
    {
        super(l,b);
        height=h;
    }
    public int volume()
    {
        return length*breadth*height;
    }
}
public class Parameters {
    public static void main(String[] args)
    {
        cuboid obj=new cuboid(10,10,20);
        System.out.println(obj.length+":"+ obj.breadth+":"+ obj.height);
        System.out.println(obj.volume());
    }
}

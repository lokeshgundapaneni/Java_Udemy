package Inheritance;
class hello
{
    int length;
    int breadth;
    int X=10;
    hello()
    {
     length=breadth=1;
    }
    hello(int length,int breadth)
    {
        this.length=length;
        this.breadth=breadth;
    }
}
class hii extends hello
{
    int height;
    int X=20;
    hii(int l,int b,int h)
    {
        super(l,b);
        this.height=h;
    }
    void display()
    {
        System.out.println(super.X);
        System.out.println(X);
    }
    int result()
    {
        return this.length*this.breadth*this.height;
    }
}
public class ThisVsSuper {
    public static void main(String[] args) {
        hii c=new hii(10,10,10);
        System.out.println(c.result());
        c.display();
    }
}

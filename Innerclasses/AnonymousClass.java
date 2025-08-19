package Innerclasses;

abstract class my
{
    abstract void show();
}
class Outer
{
    public void display()
    {
        my m=new my()
        {
         @Override
         void show()
         {
             System.out.println("hello");
         }
        };
        m.show();
    }
}
public class AnonymousClass {
    public static void main(String[] args) {
        Outer O=new Outer();
        O.display();
    }
}

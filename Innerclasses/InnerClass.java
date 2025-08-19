package Innerclasses;
class outer
{
    int x=10;
    Inner obj=new Inner();
    class Inner
    {
        int y=20;
        void Innerdisplay()
        {
            System.out.println(y);
        }
    }
    void outerdisplay()
    {
        System.out.println(x +" : "+obj.y);
        obj.Innerdisplay();
    }
}
public class InnerClass 
{
    public static void main(String[] args)
    {
        outer obj1=new outer();
        obj1.outerdisplay();
        System.out.println();
        outer.Inner obj2=obj1.new Inner();
        obj2.Innerdisplay();
    }
}

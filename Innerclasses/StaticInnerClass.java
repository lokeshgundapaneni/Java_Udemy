package Innerclasses;

class bayata
{
    int x=20;
    static int y=10;
    static class my
    {
        void show()
        {
            System.out.println(y);
        }
    }
}
public class StaticInnerClass {
    public static void main(String[] args)
    {
        bayata.my obj=new bayata.my();
        obj.show();
    }
}

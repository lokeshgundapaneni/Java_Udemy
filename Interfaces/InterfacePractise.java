package Interfaces;
interface test
{
    void meth1();
    void meth2();
}
class my implements test
{
    @Override
    public void meth1() {
        System.out.println("method 1 in my class");
    }

    @Override
    public void meth2() {
        System.out.println("method 2 in my class");
    }
    public void method3()
    {
        System.out.println("method 3 in my class");
    }
}
public class InterfacePractise {
    public static void main(String[] args)
    {
        test t=new my();
        t.meth1();
        t.meth2();
        //t.method3;       //not possible because test class(reference) is  not aware of method 3
    }
}

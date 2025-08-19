package Inheritance;
class parent
{
    public parent()
    {
        System.out.println("i am in parent Constructor");
    }
}
class child extends parent
{
    public child()
    {
        System.out.println("i am in child constructor");
    }
}
class GrandChild extends child
{
    public GrandChild()
    {
        System.out.println("i am in the GrandChild Constructor");
    }
}
public class ConstructorInInheritance {
    public static void main(String[] args) {
        GrandChild obj=new GrandChild();                 //base constructor will be executed first
    }
}

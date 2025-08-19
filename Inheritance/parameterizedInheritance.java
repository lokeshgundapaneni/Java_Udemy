package Inheritance;
class parent1
{
    parent1()
    {
        System.out.println("non-params const of parent");
    }
    parent1(int x)
    {
        System.out.println("params const of parent"+x);
    }
}
class child1 extends parent1
{
    child1()
    {
        System.out.println("non-params const of child");
    }
    child1(int y)
    {
        System.out.println("params const of child "+y);
    }
    child1(int x,int y)
    {
        super(x);
        System.out.println("params2 const of child"+y);
    }
}
public class parameterizedInheritance {
    public static void main(String[] args) {
        child1 c=new child1(10,20);
    }
}

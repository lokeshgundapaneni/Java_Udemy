package StaticAndFinal;
class hello
{
    static
    {
        System.out.println("hello 1");
    }
    static
    {
        System.out.println("hello 2");
    }
}
public class StaticBlocks {
    public static void main(String[] args) {
        System.out.println("raja shekar");
        hello h=new hello();
    }
}

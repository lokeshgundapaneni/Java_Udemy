package ExceptionHandling;

public class FinallyDemo {
    static void meth1()
    {
        try {
            throw new Exception();
        }
        catch(ArithmeticException e)
        {
            System.out.println(e.toString());
        }
        catch (Exception e)
        {
            System.out.println(e.toString());
        }
            System.out.println("finally message ");
    }
    public static void main(String[] args) {
       meth1();
    }
}

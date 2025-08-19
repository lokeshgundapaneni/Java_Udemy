package ExceptionHandling;

//creating our own exception
class NoInternetException extends Exception
{
    public String toString()
    {
        return "please connect to the internet";
    }
}
class cheakedUncheaked
{
    void f1()
    {
        try
        {
            throw new NoInternetException();
        }
        catch (NoInternetException e)
        {
            System.out.println(e.toString());
        }
    }
    void f2()
    {
        f1();
    }
    void f3()
    {
        f2();
    }
}
public class ExceptionClass {
    public static void main(String[] args) {
        cheakedUncheaked c=new cheakedUncheaked();
        c.f3();
    }
}

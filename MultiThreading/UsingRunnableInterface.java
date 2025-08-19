package MultiThreading;
class test implements Runnable
{
    public void run()
    {
        int i=1;
        while(true)
        {
            System.out.println(i+" hello");
            i++;
        }
    }
}
public class UsingRunnableInterface {
    public static void main(String[] args) {
        test t=new test();
        Thread TH=new Thread(t);
        TH.start();
        int i=1;
        while(true)
        {
            System.out.println(i+" world");
            i++;
        }
    }
}
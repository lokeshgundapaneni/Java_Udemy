package MultiThreading;
class ThreadPriorityExample extends Thread
{
    public void run()
    {
        System.out.println(Thread.currentThread().getName() + " is running with priority: " + getPriority());
    }
}
public class ThreadPriorities {
    public static void main(String[] args) {
        Thread t1=new ThreadPriorityExample();
        Thread t2=new ThreadPriorityExample();
        Thread t3=new ThreadPriorityExample();

        t1.setPriority(Thread.MIN_PRIORITY);
        t2.setPriority(Thread.NORM_PRIORITY);
        t3.setPriority(Thread.MAX_PRIORITY);

        t1.start();
        t2.start();
        t3.start();
    }
}

package MultiThreading;
class MyThread extends Thread
{
    public void run()
    {
        int i = 1;
        while(true)
        {
            System.out.println(i + " hello");
            i++;
            try {
                Thread.sleep(500);  // Sleep for 500ms to avoid busy waiting
            } catch (InterruptedException e) {
                System.out.println("Thread interrupted");
            }
        }
    }
}

public class UsingClassThread {
    public static void main(String[] args) {
        MyThread MT = new MyThread();
        MT.start();

        int i = 1;
        while(true)
        {
            System.out.println(i + " world");
            i++;
            try {
                Thread.sleep(500);  // Sleep for 500ms to avoid busy waiting
            } catch (InterruptedException e) {
                System.out.println("Thread interrupted");
            }
        }
    }
}

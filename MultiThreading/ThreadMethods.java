package MultiThreading;
class Mythread1 extends Thread {

    public void run()
    {
        int count =1;

        while(true) {
            System.out.println(Thread.currentThread().getName());
            System.out.println(count);
            count++;
        }
    }
}
public class ThreadMethods {
    public static void main(String[] args) {
        Mythread1 t = new Mythread1();
        t.start();
    }

}

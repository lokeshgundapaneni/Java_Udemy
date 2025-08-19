//package MultiThreading;
//import java.util.Scanner;
//
//class thread1 extends Thread
//{
//    public void run()
//    {
//        int i=1;
//        while(true)
//        {
//            System.out.println(i++ +" hello");
//        }
//    }
//}
//class thread2 extends Thread
//{
//    public void run()
//    {
//        Scanner sc=new Scanner(System.in);
//        int x= sc.nextInt();
//        System.out.println(x);
//    }
//
//}
//public class threading {
//    public static void main(String[] args) {
//        thread1 t1=new thread1();
//        thread2 t2=new thread2();
//        t2.start();
//        t1.start();
//    }
//}
package MultiThreading;

import java.util.Scanner;

class Thread1 extends Thread {
    public void run() {
        int i = 1;
        while (true) {
            System.out.println(i++ + " hello");
            try {
                Thread.sleep(500); // Introduce a delay to avoid hogging CPU
            } catch (InterruptedException e) {
                System.out.println("Thread1 interrupted");
            }
        }
    }
}

class Thread2 extends Thread {
    public void run() {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.println("Enter a number:");
            int x = sc.nextInt();
            System.out.println("You entered: " + x);
        } catch (Exception e) {
            System.out.println("Invalid input! Please enter a valid number.");
        } finally {
            sc.close(); // Close the scanner to release resources
        }
    }
}

public class threading {
    public static void main(String[] args) {
        Thread1 t1 = new Thread1();
        Thread2 t2 = new Thread2();
        t2.start();
        t1.start();
    }
}

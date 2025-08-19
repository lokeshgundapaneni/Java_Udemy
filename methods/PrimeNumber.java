package methods;

import java.util.Scanner;

public class PrimeNumber {
    static boolean IsPrime(int n)
    {
        if(n<=1)
            return false;
        for (int i = 2; i < n; i++) {
            if(n%i==0) {
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the Number: ");
        int n=sc.nextInt();
        boolean c=IsPrime(n);
        if(c)
        {
            System.out.println(n+ " is a prime number");
        }
        else {
            System.out.println(n +" is not a prime number");
        }

    }
}

package methods;

import java.util.Scanner;

public class GCD {
    static int gcd(int x,int y)
    {
        while(x!=y)
        {
            if(x>y)
            {
                x=x-y;
            }
            else
            {
                y=y-x;
            }
        }
     return x;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the value of M : ");
        int m=sc.nextInt();
        System.out.println("enter the value of N : ");
        int n=sc.nextInt();
        int result=gcd(m,n);
        System.out.println(result + " is the greatest common divisor");

    }
}

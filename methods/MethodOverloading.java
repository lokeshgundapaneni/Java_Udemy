package methods;

import java.util.Scanner;

public class MethodOverloading {
    static int max(int a,int b)
    {
        return a>b?a:b;
    }
    static int max(int a,int b,int c)
    {
        return a>b&&a>c?a:(b>c?b:c);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the value of A : ");
        int a=sc.nextInt();
        System.out.println("enter the value of B : ");
        int b=sc.nextInt();
        System.out.println("enter the value of C : ");
        int c=sc.nextInt();
        int e=max(a,b);
        int d=max(a,b,c);
        System.out.println(e + " is the maximum of a & b");
        System.out.println(d +" is the maximum of a,b & c");
    }
}

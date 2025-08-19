import java.util.*;
class fibanacci
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the n value");
        int n=sc.nextInt();
        if(n<=0)
        {
            System.out.println("please enter a positive number");
            return;
        }
        int a=0;
        int b=1;
        int c;
        System.out.print(a+","+b);
        for(int i=0;i<n-2;i++)
        {
            c=a+b;
            System.out.print(","+c);
            a=b;
            b=c;
        }
    }
}
import java.util.*;
class Apseries
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the a value :");
        int a=sc.nextInt();
        System.out.println("enter the d value :");
        int d=sc.nextInt();
        System.out.println("enter the n value :");
        int n=sc.nextInt();
        int term=a;
        for(int i=0;i<n;i++)
        {
            System.out.print(term + ",");
            term=term+d;
        }
    }
}
import java.util.*;
class factorial
{
    public static void main(String args[])
    {

        //multiplication table
        System.out.println("enter the table you need :");
        Scanner sc =new Scanner(System.in);
        int n=sc.nextInt();
        for(int i=1;i<=10;i++)
        {
            System.out.println(n +"*" + i + "="+(i*n));
        }
        
        //sum of n natural numbers
        System.out.println("enter the how many numbers :");
        int num=sc.nextInt();
        int total=0;
        for(int i=1;i<=num;i++)
        {
            total=total+i;
        }
        System.out.println(total);



        //factorial of a numbers
        System.out.println("enter the numbers");
        int a=sc.nextInt();
        int fact=1;
        for(int i=1;i<=a;i++)
        {
            fact=fact*i;
        }
        System.out.println(fact);

    }
}
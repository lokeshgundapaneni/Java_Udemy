import java.util.*;
class AmstrongNumber
{
    public static void main (String args[])
    {
        //printing the digits of a number 
        System.out.println("enter the number");
        Scanner sc=new Scanner(System.in);
        int number=sc.nextInt();
        int count=0;
        int sum=0;
        int n=number;
        while(number>0)
        {
            int remainder=number%10;
            count=count+1;
            number=number/10;
            sum=sum+(remainder*remainder*remainder);
            System.out.println(remainder);
        }
        System.out.println("number of digits :"+count);
        if(n==sum)
        {
            System.out.println("it is a amstrong number");
        }
        else{
            System.out.println("it is not a amstrong number");
        }
        

        //reversing a number 
        int rev=0,r;
        int num=n;
        while(n>0)
        {
            r=n%10;
            rev=(rev*10)+r;
            n=n/10;
        }
        System.out.println("reversed number :"+rev);
        if(rev==num)
        {
            System.out.println("it is a palindrome");
        }
        else
        {
            System.out.println("it is not a palindrome");
        }



    }
}
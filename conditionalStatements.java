import java.util.*;
class conditionalStatements
{
    public static void main(String args[])
    {
        // if else statements
        System.out.println("enter the number :");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        if(n%2==0)
        {
        System.out.println(n + " is a even number");
        }
        else 
        {
            System.out.println(n + " is a odd number");
        }



        //young or old according to the age
        System.out.println("enter the your age");
        int age=sc.nextInt();
        if(age>14&&age<55)
        {
            System.out.println("you are young");
        }
        else{
            System.out.println("you are old");
        }


        //to check the grade for the marks
        System.out.println("enter the marks of m1");
        int m1=sc.nextInt();
        System.out.println("enter the marks of m2");
        int m2=sc.nextInt();
        System.out.println("enter the marks of m3");
        int m3=sc.nextInt();
        int total=(m1+m2+m3);
        float average=total/3;
        if(average>90)
        {
            System.out.println("your  grade is outstanding");
        }
        else if(average>80&&average<=90)
        {
            System.out.println("your grade is A+");
        }
        else if(average>70&&average<=80)
        {
            System.out.println("your grade is A");
        }
        else 
        {
            System.out.println("your grade is B");
        }



        //finding the radix of the number
        
        String Str="AF12D";
        if(Str.matches("[01]+"))
        {
            System.out.println("the given numbers are binary numbers     radix=2");
        }
        else if(Str.matches("[0-7]+"))
        {
            System.out.println("the given number is a octal number  radix=8");
        }
        else if(Str.matches("[0-9A-F]+")){
            System.out.println("the given number is a hexadecimal number  radix=16");
        }
        else{
            System.out.println("the given number is invalid");
        }



        //leap year or not
        System.out.println("enter the year :");
        int year=sc.nextInt();
        if(year%4==0)
        {
            if(year%100==0)
            {
                if(year%400==0)
                {
                    System.out.println("it is a leap year");
                }
                else
                {
                    System.out.println("it is not a leap year");
                }
            }
            else
            {
                System.out.println("it is a leap year");
            }
        }
        else
        {
            System.out.println("it is not a leap year");
        }


        
    }
}
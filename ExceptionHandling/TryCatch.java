package ExceptionHandling;

import java.util.Scanner;

public class TryCatch {
    public static void main(String[] args){
        int a,b,c;
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the two numbers");
        a= sc.nextInt();
        b=sc.nextInt();
        //exception handling makes the program robust
        try {
            c = a / b;
            System.out.println("result of division is : "+c);
        }
        catch (ArithmeticException e)
        {
            System.out.println("denominator should not be Zero --------->"+e );
        }
        System.out.println("bye");
    }


}

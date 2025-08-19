import java.util.*;
class Scaner{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        sc.useRadix(10);
        int a=sc.nextInt();
        Float b=sc.nextFloat();
        Float c=a+b;
        System.out.println("sum is:"+c);

    }
}
package methods;

import java.util.Scanner;

public class Introduction {
     int max(int x, int y)
    {
        if(x>y)
            return x;
        else
            return y;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the elements of a :");
        int a= sc.nextInt();
        System.out.println("enter the elements of b :");
        int b=sc.nextInt();
        int c;
        Introduction obj=new Introduction();
        c=obj.max(a,b);
        System.out.println("max element is: " + c);
    }
}

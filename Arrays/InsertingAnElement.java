package Arrays;

import java.util.Scanner;

public class InsertingAnElement
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter the number of elements in an  array :");
        int n=sc.nextInt();
        int arr6[]=new int[n+1];
        System.out.print("enter the elements in the array :");
        for (int i = 0; i < n; i++)
        {
            arr6[i]=sc.nextInt();
        }
        System.out.println("enter the element which should be inserted:");
        int E=sc.nextInt();
        System.out.println("enter at which index the element should be inserted :");
        int I=sc.nextInt();
        for (int i = n-1; i>=I ; i--)
        {
                arr6[i+1]=arr6[i];
        }
        arr6[I] = E;
        for(int x :arr6)
        {
            System.out.print(x + " ");
        }
    }
}

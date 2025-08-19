package methods;

import java.util.Scanner;

public class ObjectAsParameters {
    static void update(int a[])
    {
         a[0]=10;
    }
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        int arr[]=new int[5];
        System.out.println("enter the elements of the array :");
        for (int i = 0; i < 5; i++) {
            arr[i]=sc.nextInt();
        }
        for(int x :arr)
        {
            System.out.println(x);
        }
        update(arr);
        System.out.println("elements after the updation");
        for(int x :arr)
        {
            System.out.println(x);
        }
    }
}

package methods;

import java.util.Scanner;

public class maxUsingVarargs {
    static int max(int ...arr)
    {
        if(arr.length==0)
            return Integer.MIN_VALUE;
        int max=0;
        for (int i = 0; i <= arr.length; i++) {
            if(arr[i]>max)
                max=arr[i];
            return max;
        }
        return max;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the number of values that is to be passed  :");
        int n=sc.nextInt();
        int arr[]=new int[n];
        System.out.println("enter the elements of the array  :");
        for (int i = 0; i < arr.length; i++) {
            arr[i]= sc.nextInt();
        }
        int c=max(arr);
        System.out.println("maximum element in the array is :"+c);

    }
}

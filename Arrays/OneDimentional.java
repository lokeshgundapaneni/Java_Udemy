package Arrays;

import java.util.Scanner;

public class OneDimentional {
    public static void main(String[] args) {
        int arr1[]=new int[10];
        System.out.println("enter the elements in the array");
        Scanner sc=new Scanner(System.in);
        for(int i=0;i<arr1.length;i++)
        {
            arr1[i]=sc.nextInt();
        }
        int sum=0;
        for (int i = 0; i < arr1.length; i++)
        {
            sum=sum+arr1[i];
        }
        System.out.println("sum is : "+sum);

    }
}

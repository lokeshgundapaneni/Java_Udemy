package Arrays;

import java.util.Scanner;

public class SearchAnElement {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter the number of elements in an  array :");
        int n=sc.nextInt();
        int arr2[]=new int[n];
        System.out.print("enter the elements in the array :");
        for (int i = 0; i < arr2.length; i++) {
            arr2[i]=sc.nextInt();
        }
        System.out.print("enter the element that is to be searched : ");
        int key=sc.nextInt();
        for(int x : arr2)
        {
            if(x==key)
            {
                System.out.println(key+" is found in the array at :" + x);
                System.exit(0);
            }
        }
        System.out.println("key element is not found in the array");


    }
}

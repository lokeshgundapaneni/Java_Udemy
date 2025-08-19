package Arrays;

import java.util.Scanner;

public class copyingAnArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of elements in the array: ");
        int n = sc.nextInt();

        int arr8[] = new int[n];
        System.out.print("Enter the elements in the array: ");
        for (int i = 0; i < n; i++) {
            arr8[i] = sc.nextInt();
        }
        int B[]=new int[n];
        int j=0;
        for (int i = 0; i < n; i++) {
            B[j++]=arr8[i];
        }

        for(int x : B)
        {
            System.out.print(x + " ");
        }
        System.out.println("");
        int C[]=new int[n];
        int k=0;
        for (int i = n-1; i >=0; i--) {
            C[k++]=arr8[i];
        }

        for(int x : C)
        {
            System.out.print(x + " ");
        }

    }
}

package Arrays;

import java.util.Scanner;

public class RotatingAnArray {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter the number of elements in an  array :");
        int n=sc.nextInt();
        int arr5[]=new int[n];
        System.out.print("enter the elements in the array :");
        for (int i = 0; i < arr5.length; i++) {
            arr5[i]=sc.nextInt();
        }
        sc.nextLine();
        System.out.print("enter which shift should be done(left/right):");
        String Str=sc.nextLine();
        if(Str.equalsIgnoreCase("left"))
        {
            int temp1=arr5[0];
            for (int i = 1; i < arr5.length; i++) {
                arr5[i-1]=arr5[i];
            }
            arr5[arr5.length-1]=temp1;
            for(int x :arr5) {
                System.out.print(x+" ");
            }
        }
        else if(Str.equalsIgnoreCase("right"))
        {
            int temp2 =arr5[arr5.length-1];
            for (int i = arr5.length-1; i >0; i--) {
                arr5[i]=arr5[i-1];
            }
            arr5[0]= temp2;
            for(int x :arr5) {
                System.out.print(x+" ");
            }
        }
    }
}

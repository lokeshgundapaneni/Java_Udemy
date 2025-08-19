package methods;

import java.sql.SQLOutput;
import java.util.Scanner;

public class VariableArguments {
    static void show(int ...num)
    {
        for(int x:num)
            System.out.println(x);
    }
    static void showList(int start,String ...name) {
        for (int i = 0; i <name.length; i++)
        {
            System.out.println(start+". "+name[i]);
            start++;
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the number of elements :");
        int n=sc.nextInt();
        int arr[]=new int[n];
        System.out.println("enter the elements of the array  :");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        show(arr);
        show(new int[]{1,2,3,4,5,6,7,8,9});
        show();
        showList(5,"loki","shruthi","vijetha","srija","harshith","rathan");

    }
}

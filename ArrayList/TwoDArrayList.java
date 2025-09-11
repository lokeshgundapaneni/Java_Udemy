package ArrayList;

import java.util.ArrayList;
import java.util.Scanner;

public class TwoDArrayList {
    public static void main(String[] args) {
        System.out.println("Enter the values in the arraylist");
        Scanner sc=new Scanner(System.in);
        ArrayList<ArrayList<Integer>> TwoD=new ArrayList<>();

        //initialization
        for(int i=0;i<3;i++)
        {
            TwoD.add(new ArrayList<>());
        }
        
        //adding the values
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                TwoD.get(i).add(sc.nextInt());
            }
        }

        System.out.println(TwoD);
    }
}

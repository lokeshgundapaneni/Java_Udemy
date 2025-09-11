package ArrayList;
import java.util.ArrayList;
import java.util.Scanner;

public class ArrayListExample {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the values in the ArrayList");
        ArrayList<Integer> list= new ArrayList<Integer>();
        for (int i = 0; i < 5; i++) {
            list.add(sc.nextInt());
        }

        for (int i = 0; i < 5; i++) {
            System.out.print(" "+list.get(i));
        }
    }
}

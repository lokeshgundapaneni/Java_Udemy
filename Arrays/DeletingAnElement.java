package Arrays;

import java.util.Scanner;

public class DeletingAnElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of elements in the array: ");
        int n = sc.nextInt();

        int[] arr7 = new int[n];
        System.out.print("Enter the elements in the array: ");
        for (int i = 0; i < n; i++) {
            arr7[i] = sc.nextInt();
        }

        System.out.println("Enter the element which should be deleted: ");
        int E = sc.nextInt();

        int[] NewArr = new int[n - 1];
        boolean found = false;
        int j = 0;

        for (int i = 0; i < n; i++) {
            if (arr7[i] != E) {
                if (j < n - 1) {
                    NewArr[j++] = arr7[i];
                }
            } else {
                found = true;
            }
        }

        if (found) {
            System.out.println("Element deleted successfully. New array is: ");
            for (int i = 0; i < j; i++) {
                System.out.print(NewArr[i] + " ");
            }
        } else {
            System.out.println("Element not found in the array.");
        }
    }
}

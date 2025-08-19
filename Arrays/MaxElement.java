package Arrays;

public class MaxElement {
    public static void main(String[] args) {
        int arr3[]={10,7,5,3,37,80,60,54};
        int max=arr3[0];
        for (int i = 0; i < arr3.length; i++) {
            if(arr3[i]>max)
            {
                max=arr3[i];
            }
        }
        System.out.println("maximum element is : "+max);
    }
}

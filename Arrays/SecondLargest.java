package Arrays;

public class SecondLargest {
    public static void main(String[] args) {
        int arr4[]={12,43,45,43,65,54,87,45,95,100,56};
        int max1=arr4[0];
        int max2=arr4[0];
        for (int i = 0; i < arr4.length; i++) {
            if(arr4[i]>max1)
            {
                max2=max1;
                max1=arr4[i];
            }
            else if(arr4[i]>max2)
            {
                max2=arr4[i];
            }
        }
        System.out.println("Second largest element is :"+max2);

    }
}

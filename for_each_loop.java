import java.util.*;
class for_each_loop
{
    public static void main(String args[])
    {
        Scanner sc =new Scanner(System.in);
        System.out.println("enter the number of elements in the array");
        int n=sc.nextInt();
        int num[]=new int[n];
        num[0]=1;
        num[1]=1;
        num[2]=1;
        num[3]=1;
        for(int arr[]:num)
        {
            for(int m:arr)
            {
                System.out.println(m + " ");
            }
        }
    }
}


// import java.util.*;
// class for_each_loop
// {
//     public static void main(String args[])
//     {
//         System.out.println("enter the number:");
//         Scanner sc =new Scanner(System.in);
//         int n=sc.nextInt();
//         int c=n;
//         int sum=0;
//         while(n>0)
//        {
//           int rev=n%10;
//           sum=sum*10+(rev);
//           n=n/10;
//        }
//     if(sum==c)
//     {
//         System.out.println( "it is a palindrome ");
//     }
//     else{
//         System.out.println("it is not a palindrome");
//     }
//     }
// }

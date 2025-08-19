import java.util.*;
class patterns
{
    public static void main(String args[])
    {
        for(int i=1;i<=5;i++)
        {
            for(int j=1;j<=5;j++)
            {
                System.out.print(j+" ");
            }
            System.out.println();
        }

System.out.println();

        //pattern1
        for(int i=1;i<=5;i++)
        {
            for(int j=1;j<=5;j++)
            {
                System.out.print(i+" ");
            }
            System.out.println();
        }
System.out.println();
        

        //pattern2
        for(int i=1;i<=5;i++)
        {
            for(int j=1;j<=5;j++)
            {
                System.out.print((i+j) +" ");
            }
            System.out.println();
        }
System.out.println();
        //pattern3
        int count=0;
        for(int i=1;i<=5;i++)
        {
            for(int j=1;j<=5;j++)
            {
                count++;
                System.out.format("%02d ",count);
            }
            System.out.println();
        }
System.out.println();

        //pattern4
        for(int i=1;i<=5;i++)
        {
            for(int j=1;j<=i;j++)
            {
                System.out.print(j+" ");
            }
            System.out.println();
        }
System.out.println();
        //pattern5
        int cou=0;
        for(int i=1;i<=5;i++)
        {
            for(int j=1;j<=i;j++)
            {
                cou++;
                System.out.print(cou+" ");
            }
            System.out.println();
        }
System.out.println();


        //pattern6
        for(int i=1;i<=5;i++)
        {
            for(int j=1;j<=5-i+1;j++)
            {
                System.out.print(j +" ");
            }
            System.out.println();
        }
System.out.println();
        //pattern7
        for(int i=1;i<=5;i++)
        {
            for(int j=1;j<=5;j++)
            {
                if(j>=i)
                {
                    System.out.print("*");
                }
                else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
System.out.println();

        //pattern8
        for(int i=1;i<=5;i++)
        {
            for(int j=1;j<=5;j++)
            {
                if(i+j>5)
                {
                    System.out.print("*");
                }
                else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
System.out.println();
        //pattern9
        int n=5;
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<n-i-1;j++)
            {
                System.out.print(" ");
            }
            for(int j=0;j<2*i+1;j++)
            {
                System.out.print("*");
            }
            for(int j=0;j<n-i-1;j++)
            {
                System.out.print(" ");
            }
            System.out.println();

        }
System.out.println();

        //pattern10
        int num=5;
        for(int i=0;i<num;i++)
        {
            for(int j=0;j<=i;j++)
            {
                System.out.print(" ");
            }
            for(int j=0;j<(2*num-1)-(2*i);j++)
            {
                System.out.print("*");
            }
            for(int j=0;j<=i;j++)
            {
                System.out.print(" ");
            }
            System.out.println();

        }
System.out.println();

        //pattern11
        int a = 5;
        
        for (int i = 1; i <= 2 * a - 1; i++) {
            int stars = i;
            if (i > a) {
                stars = 2 * a - i;
            }
            for (int j = 1; j <= stars; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
System.out.println();


        //pattern12
        int b=5;
        int start=1;
        for(int i=0;i<b;i++)
        {
            if(i%2==0)
            {
                start=1;
            }
            else
            {
                start=0;
            }
            for(int j=0;j<=i;j++)
            {
                System.out.print(start);
                start=1-start;
            }
            System.out.println();
        }
System.out.println();


        //pattern13
        for(int i=1;i<=n;i++)
        {
            for(int j=1;j<i;j++)
            {
                System.out.print(j);
            }
            for(int j=1;j<=2*n-2*i;j++)
            {
                System.out.print(" ");
            }
            for(int j=i-1;j>=1;j--)
            {
                System.out.print(j);
            }
            System.out.println();
        }
System.out.println();
        //pattern14
        for(int i=1;i<=n;i++)
        {
            for(int j=1;j<i;j++)
            {
                System.out.print("*");
            }
            for(int j=1;j<=2*n-2*i;j++)
            {
                System.out.print(" ");
            }
            for(int j=i-1;j>=1;j--)
            {
                System.out.print("*");
            }
            System.out.println();
        }
System.out.println();



    }
}
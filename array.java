//multivariable arrays in java
class arrays
{
    public static void main(String a[])
    {
        int nums[][]=new int[3][3];
       
        nums[0][0]=1;
        nums[0][1]=2;
        nums[0][2]=3;
        nums[1][0]=5;
        nums[1][1]=6;
        nums[1][2]=7;
        nums[2][1]=2;
        nums[2][2]=5;
        nums[2][0]=5;
        for(int i=0;i<3;i++)
        {
            for(int j=0;j<3;j++)
            {
             System.out.print(nums[i][j]+" ");
            }
        System.out.println();
        }
    }
}
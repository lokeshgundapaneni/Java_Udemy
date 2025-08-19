//jagged arrays
class jagged
{
    public static void main(String a[])
    {
        int nums[][]=new int[3][];
        nums[0]=new int[3];
        nums[1]=new int[4];
        nums[2]=new int[2];

        nums[0][0]=21;
        nums[0][1]=22;
        nums[0][2]=23;
        nums[1][0]=24;
        nums[1][1]=25;
        nums[1][2]=26;
        nums[1][3]=27;
        for(int i=0;i<nums.length;i++)
        {
            for(int j=0;j<nums[i].length;j++)
            {
             System.out.print(nums[i][j]+" ");
            }
        System.out.println();
        }
    }
}
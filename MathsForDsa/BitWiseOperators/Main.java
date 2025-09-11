package MathsForDsa.BitWiseOperators;

import com.sun.security.jgss.GSSUtil;

public class Main {
    public static void main(String[] args) {
//        BitWise b=new BitWise();
//        System.out.println(b.isOdd(5));
        int[] nums={2,2,3,2,7,7,8,7,8,8};
//        System.out.println(b.findUnique(num));
//        System.out.println(b.IthBit(45,6));
//        System.out.println(b.Unique(num));
        System.out.println(findSingle(nums));
        int[][] arr={{1,1,0,0},{1,0,1,1},{1,1,0,0}};
        Solution s=new Solution();
        System.out.println(s.flipAndInvertImage(arr));

    }
    public static int findSingle(int[] nums){
        int target=0;
        int[] total=new int[32];
        for(int i=31;i>=0;i--){
            int sum=0;
            for(int j=0;j<nums.length;j++){
                sum=sum+(1&nums[j]);
                nums[j]=nums[j]>>1;
            }
            total[i]=sum%3;
        }
        for (int i = 0; i < 32; i++) {
            target = (target << 1) | total[i];
        }
        return target;
    }
}
class BitWise
{
    public boolean isOdd(int n)
    {
        return (n&1)==1;
    }
    public int findUnique(int[] num)
    {
        int unique=0;
        for(int n:num)
        {
            unique=unique^n;
        }
        return unique;
    }

    public int IthBit(int num,int i)
    {
       return (num&(1<<(i-1)))==0?0:1;
    }

    public int Unique(int[] nums)
    {
        int result = 0;
        for (int i = 0; i < 32; i++) {
            int count = 0;
            for (int n : nums) {
                if ((n >> i & 1) == 1) {
                    count++;
                }
            }
            if (count % 3 != 0) {
                result |= (1 << i);
            }
        }
        return result;
    }

  public static int findSingle(int[] nums){
        int target=0;
        int[] total=new int[32];
        for(int i=31;i>=0;i++){
            int sum=0;
            for(int j=0;j<nums.length;j++){
                sum=sum+(1&nums[j]);
                nums[j]=nums[j]>>1;
            }
            total[i]=sum%3;
        }
        for(int i:total){
            target=target|i;
            target=target<<1;
        }
        return target;
  }

}


class Solution {
    public int[][] flipAndInvertImage(int[][] image) {
        for(int[] row:image)
        {
            for(int i=0;i<(image[0].length+1)/2;i++)
            {
                int temp=row[i]^1;
                row[i]=row[image[0].length-i-1]^1;
                row[image[0].length-i-1]=temp;
            }
        }
        return image;
    }
}

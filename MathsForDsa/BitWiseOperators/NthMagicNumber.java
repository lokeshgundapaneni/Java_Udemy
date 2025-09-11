package MathsForDsa.BitWiseOperators;

public class NthMagicNumber {
    public static void main(String[] args) {
       // approach1(6);
        approach2(6);
    }

    private static void approach2(int num)
    {
        int base=5;
        int sum=0;
        while(num>0)
        {
          int last= num&1;
          num=num>>1;
          sum=sum+last*base;
          base=base*5;
        }
        System.out.println(sum);
    }

    public static void approach1(int num)
    {
        int sum=0;
        for (int i = 1; i<=3; i++) {
            sum=sum+(num&1)*(int)Math.pow(5,i);
            num=num>>1;
        }
        System.out.println(sum);
    }
}

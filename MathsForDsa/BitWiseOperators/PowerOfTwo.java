package MathsForDsa.BitWiseOperators;

public class PowerOfTwo {
    public static void main(String[] args) {
        int num=10;
        int cnt=0;
        while(num>0)
        {
            int sum=num&1;
            if(sum==1) {
                cnt++;
            }
            num = num >> 1;
        }
        if(cnt==1)
        {
            System.out.println("it is a power of 2");
        }
        else {
            System.out.println("it is a not power of 2");
        }
    }
}

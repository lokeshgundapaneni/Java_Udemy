package MathsForDsa.BitWiseOperators;

public class FindingNoOfDigits {
    public static void main(String[] args) {
        int n=3256;
        int cnt=(int)Math.log10(n)+1;
        System.out.println(cnt);
    }
}

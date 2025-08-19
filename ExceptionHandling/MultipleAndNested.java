package ExceptionHandling;

public class MultipleAndNested {
    public static void main(String[] args) {
        int A[]={10,20,30,50,0};
        try
        {
            int c =A[0]/A[4];
            System.out.println("division is : "+c);
            try {
                System.out.println(A[5]);
            }
            catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("element is not fount at that index    ----------->"+e);
            }
        }
        catch (ArithmeticException e)
        {
            System.out.println("denominator should not be zero ------------>"+e);
            System.out.println(e.getStackTrace());
        }
    }
}

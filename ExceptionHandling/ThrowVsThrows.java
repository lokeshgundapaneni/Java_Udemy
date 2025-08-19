package ExceptionHandling;
class NoNegativeDimentions extends Exception
{
    String getmessage()
    {
        return "no negative dimentions for the rectangle";
    }
}
public class ThrowVsThrows
{
    static int area(int l,int b) throws NoNegativeDimentions
    {
        if(l<0||b<0)
            throw new NoNegativeDimentions();
        return l*b;
    }
    static void meth1() throws NoNegativeDimentions
    {
        System.out.println(area(-10,5));
    }
}
 class main
 {
     public static void main(String[] args) {
         try {
             ThrowVsThrows t=new ThrowVsThrows();
             t.meth1();
         }
         catch(NoNegativeDimentions e)
         {
             System.out.println(e.getmessage());
         }
     }
 }

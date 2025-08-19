package StaticAndFinal;
class A
{
    final int X=10;  //also directly initialized
    final int MAX;
    final int MIN;

    //it can initialized saperately using block
    {
        MAX=10;
    }
    //final variables are also initialized using constructor
    A(int MIN)
    {
        this.MIN=MIN;
    }
}
public class FinalVariables {
    public static void main(String[] args) {
        A x=new A(60);
        System.out.println(x.X+":"+x.MAX+":"+x.MIN);
    }
}

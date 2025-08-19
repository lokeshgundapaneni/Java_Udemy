package JavaLangPackage;
enum GRADES
{
    A(9),B(8),C(7),D(6),F(5);
    public int value;
    private GRADES(int value)
    {
        this.value=value;
    }
    public int getValue()
    {
        return value;
    }
}
public class Enum {
    public static void main(String[] args) {
        GRADES G=GRADES.F;
        System.out.println(G+"->"+G.getValue());
        //values() method
        for(GRADES GR:GRADES.values())
        {
            System.out.print(GR+" ");
        }
        System.out.println();
        //ordinal()
        //return the index
        GRADES GD=GRADES.D;
        System.out.println(GD.ordinal());

    }
}

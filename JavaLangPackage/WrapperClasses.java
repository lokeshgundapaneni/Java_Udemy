package JavaLangPackage;

public class WrapperClasses {
    public static void main(String[] args) {
        Integer a=Integer.valueOf(10);
        Integer b=20;
        Integer c=Integer.valueOf("30");
        int d=a.intValue();
        System.out.println(d);
        Byte v=Byte.valueOf("25");
        byte n=v.byteValue();
        System.out.println(n);
        Float m=Float.valueOf(55f);    //Autoboxing
        float x=m.floatValue();          //Autounboxing
        System.out.println(x);


        //CHARACTER
        Character e=Character.valueOf('A');
        boolean f=Character.isLetter('t');
        boolean g=Character.isDigit('2');
        boolean h=Character.isWhitespace(' ');
        Character i=Character.toUpperCase('c');
        Character j=Character.toLowerCase('D');


    }
}

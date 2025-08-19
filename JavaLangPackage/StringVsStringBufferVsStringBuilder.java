package JavaLangPackage;

public class StringVsStringBufferVsStringBuilder {
    public static void main(String[] args) {
        //String
        String str1=new String("hello");
        System.out.println(str1);
        str1=str1+"world";
        System.out.println(str1);  //both are referencing to the different objects

        //StringBuffer
        //mutable
        //threadsafe
        //slower than stringBuilder
        StringBuffer str3=new StringBuffer("hello");
        str3.append(" world");
        System.out.println(str3);

        //StringBuilder
        //mutable
        //not threadSafe
        //fast
        StringBuilder str4=new StringBuilder("lokesh");
        str4.append("gundapaneni");
        System.out.println(str4);
    }
}

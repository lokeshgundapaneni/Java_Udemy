package StringAndStringBuilder;

public class Main {
    public static void main(String[] args) {
        //string pool
        String name1="lokesh";
        String name2="loki";
        System.out.println(name2);
        System.out.println(name1==name2);
        System.out.println(name2.hashCode());

        name2="lokesh";
        System.out.println(name1==name2);
        System.out.println(name2.hashCode());

//        comparison();
//        equalsMethod();
//        usingToString();
        PrettyPrinting();
    }

    private static void PrettyPrinting() {
        System.out.printf("pi: %.3f",Math.PI);
    }

    private static void usingToString() {
        System.out.println(105);
        System.out.println("ramanaiah");
        System.out.println(new int[]{10,20,30,40,50});
    }

    private static void equalsMethod() {
        String name1=new String("ganesh");
        String name2=new String("ganesh");

        System.out.println(name1.equals(name2));
    }

    private static void comparison() {
        String name1=new String("ganesh");
        String name2=new String("ganesh");

        System.out.println(System.identityHashCode(name1));
        System.out.println(System.identityHashCode(name2));
   }
}

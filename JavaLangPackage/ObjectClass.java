package JavaLangPackage;
class MyClass
{
    public String toString()
    {
        return "my Object";
    }
    public int hashCode()
    {
        return 100;
    }
}
class MyClass1 extends MyClass
{
    public boolean equals(Object o1)
    {
        return this.hashCode()==o1.hashCode();
    }
//    public void wait(),notify(),notifyAll()
//    {
          // this methods cannot be overriden
          //those are used for thread communication
//    }
}
public class ObjectClass {
    public static void main(String[] args) {
        MyClass o1=new MyClass();
        System.out.println(o1.toString());
        System.out.println(o1.hashCode());
        System.out.println(o1.getClass());
        MyClass1 o2=new MyClass1();
        System.out.println(o2.equals(o1));

    }
}

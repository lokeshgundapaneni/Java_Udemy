package StaticAndFinal;

public class StaticExample2 {
    static void show()
    {
        System.out.println("hello");
        //non static method canot be accesed in static method
        //to acces the display method in show method we created a instance of the StaticExample2
        StaticExample2 s=new StaticExample2();
        s.display();
    }
    void display()
    {
        System.out.println("world");
    }
    static  void greetings()
    {
        System.out.println("namastey lokesh");
    }
    public static void main(String[] args) {
        //proper way to access the static variables/methods are using the class name
        StaticExample2.show();
        StaticExample2.greetings();
    }
}

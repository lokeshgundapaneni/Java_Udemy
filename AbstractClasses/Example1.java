package AbstractClasses;

abstract class Super {
    Super() {
        System.out.println("I am in the super class constructor");
    }

    public void meth1() {
        System.out.println("I am in meth1 in super class");
    }

    public abstract void meth2();
}

class Sub extends Super {
    @Override
    public void meth2() {
        System.out.println("Implementing the abstract method in sub class");
    }
}

public class Example1 {
    public static void main(String[] args) {
        // Super s1 = new Super(); // Cannot instantiate an abstract class
        Sub s2 = new Sub();       // Creates an instance of Sub
        s2.meth1();              // Calls the static method in Super (via Sub)
        s2.meth2();               // Calls the instance method in Sub
    }
}


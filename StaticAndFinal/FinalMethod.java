package StaticAndFinal;

class Hello {
    final void wish() {
        System.out.println("say hello");
    }
}

class Hii extends Hello {
    // We cannot override the `wish` method because it is final in the `Hello` class

    void namastey() {
        System.out.println("namastey");
    }
}

public class FinalMethod {
    public static void main(String[] args) {
        Hii h = new Hii();
        h.namastey();
        h.wish(); // Calls the final method from the `Hello` class
    }
}

//final classes are cannot be inherited by subclasses

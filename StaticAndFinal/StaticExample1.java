package StaticAndFinal;

public class StaticExample1 {
    int id;
    String name;
    static String college;
    StaticExample1(int id, String name, String college)
    {
        this.id=id;
        this.name=name;
        StaticExample1.college=college;
    }
    void display()
    {
        //here both the college name will be same because college is a static,eventhough we give different values
        //if we change the college that will effect to all the instances
        System.out.println(id+":"+name+":"+college);
    }
    public static void main(String[] args)
    {
        StaticExample1 s1=new StaticExample1(1,"lokesh","VaagdeviCollege");
        StaticExample1 s2=new StaticExample1(2,"rathan","Vaagdevi");
        s1.display();
        s2.display();
    }
}
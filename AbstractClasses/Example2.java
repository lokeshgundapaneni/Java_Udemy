package AbstractClasses;
abstract class Hospital
{
    abstract void emergency();
    abstract void appointment();
    abstract void admit();
    abstract void billing();
}
class myHospital extends Hospital
{
    @Override
    void emergency()
    {
        System.out.println("there is an emergency");
    }
    @Override
    void appointment()
    {
        System.out.println("there is an appointment");
    }
    @Override
    void admit()
    {
        System.out.println("there is an administration");
    }
    @Override
    void billing()
    {
        System.out.println("there is a billing section");
    }
}
public class Example2 {
    public static void main(String[] args) {
        Hospital h=new myHospital();
        h.admit();
        h.emergency();
        h.appointment();
        h.billing();
    }
}

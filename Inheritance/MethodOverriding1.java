package Inheritance;
class car
{
    public void Start()
    {
        System.out.println("car is started ");
    }
    public void ChangeGear()
    {
        System.out.println("changing the gear of the car");
    }
    public void Accelerate()
    {
        System.out.println("car speed is increasing");
    }
}
class LuxuryCar extends car
{
    public void opentop()
    {
        System.out.println("Luxurycar top is opening");
    }
    public void ChangeGear()
    {
        System.out.println("changing the gear of the LuxuryCar");
    }
}
public class MethodOverriding1 {
    public static void main(String[] args)
    {
        car L=new LuxuryCar();
        L.Start();
        L.Accelerate();
        L.ChangeGear();           //method has been overridden in the sub class
        //L.opentop();
    }
}

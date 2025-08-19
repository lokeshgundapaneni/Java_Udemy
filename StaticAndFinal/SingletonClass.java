package StaticAndFinal;
class CoffeeMachine
{
    static private CoffeeMachine my=null;
    private float coffeeQty;
    private float waterQty;
    private float sugarQty;
    private float milkQty;

    private CoffeeMachine()
    {
        coffeeQty=1;
        waterQty=1;
        sugarQty=1;
        milkQty=1;
    }
    static public CoffeeMachine getInstance()
    {
        if(my==null)
        {
            my=new CoffeeMachine();
        }
        return my;
    }

}
public class SingletonClass {
    public static void main(String[] args) {
        CoffeeMachine cm1=CoffeeMachine.getInstance();
        CoffeeMachine cm2=CoffeeMachine.getInstance();
        CoffeeMachine cm3=CoffeeMachine.getInstance();
        System.out.println(cm1 +":"+cm2+":"+cm3);
        if(cm1==cm2 && cm1==cm3)
        {
            System.out.println("same");
        }

    }
}

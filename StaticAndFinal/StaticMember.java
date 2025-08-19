package StaticAndFinal;

 class HfDeluxe
{
    int a,b;
    static float price=100000;
    static double OnRoadPrice(String city)
    {
       // System.out.println(a);               //non static elemnts not allowed in static methods
        switch(city)
        {
            case "delhi":
                return price+(price*0.10);
            case "mumbai":
                return price+(price*0.05);
            default:
                return price;
        }
    }
}
public class StaticMember {
    public static void main(String[] args) {
        HfDeluxe Hf=new HfDeluxe();
        Hf.OnRoadPrice("delhi");

        System.out.println(HfDeluxe.price);
        System.out.println(HfDeluxe.OnRoadPrice("mumbai"));
        System.out.println(HfDeluxe.OnRoadPrice("delhi"));
    }
}

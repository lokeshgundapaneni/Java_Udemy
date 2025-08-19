import java.util.*;
class Purchasing
{
    public String pen(int cost)
    {
        if(cost>=10)
            return "pen";
        return "you do not have enough money";
    }
    public String books(int bookfee)
    {
        if (bookfee>=300)
            return "books";
        return "do not have enough money to buy books";
    }
}
class Demo
{
    public static void main(String args[])
    {
        Purchasing obj=new Purchasing();
        String result1=obj.pen(10);
        System.out.println(result1);
        String result2=obj.books(150);
        System.out.println(result2);
    }
}

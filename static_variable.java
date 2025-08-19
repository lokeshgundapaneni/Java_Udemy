class mobile
{
    int price;
    static String model;     //static word
    String name;     
    public void show()
    {
        System.out.println(name +" : "+price +" : "+model);
    }
}
class static_variable
{
    public static void main(String args[])
    {
        mobile obj1= new mobile();
        obj1.price=1000000;
        obj1.name="iphone";
        mobile.model="phone";   //we changed only model at obj1 but automatically obj2 also allocated with the same name
                               //also we use class name to call that variable
        mobile obj2= new mobile();
        obj2.price=2000000;
        obj2.name="samsung";
        mobile.model="smartphone";

        obj1.model="phone";
        obj1.show();   
        obj2.show();

    }
}
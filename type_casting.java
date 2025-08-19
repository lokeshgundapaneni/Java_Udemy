class type_casting
{
    public static void main(String args[])
    {
        byte b=125;
        int a = b;  //implicict casting[widening casting]-lower datatype is converted into higher datatype  //there is no loss in data
        System.out.println(a);

        int p=296;
        byte q =(byte)p;//explicit casting[narrow casting]-higher datatype is converted into lower datattype   //there is a data loss
        System.out.println(q);

        float f =15.7f;
        int r =(int)f;//explicit casting and there is a data loss
        System.out.println(r);

        byte e=23;
        byte t=10;
        int result=e*t; //type promotion-automatically type will be promoted
        System.out.println(result);
    }
}